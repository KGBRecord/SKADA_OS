#!/usr/bin/env python3
"""Lint commit messages / PR titles / PR bodies against the user's standard.

Standard: references/commit-and-pr-standard.md. Local copy for SKADA OS (see the ATTRIB comment).

Usage:
  lint_git_msg.py --range origin/main..HEAD        # every non-merge commit in the range
  lint_git_msg.py --title "feat(map): add x"       # a PR title (or one commit subject)
  lint_git_msg.py --pr 7 [--repo OWNER/REPO]        # PR title + body via gh
  lint_git_msg.py --msg-file .git/COMMIT_EDITMSG    # usable as a commit-msg hook
Exit 0 = clean (an empty --range is clean: "OK (0 checked)"), 1 = violations,
2 = usage error or an unreadable git range. Nothing is rewritten.
"""
import argparse, json, re, subprocess, sys

TYPES = "feat|fix|refactor|docs|test|ci|chore|perf|style|build|revert"
SUBJECT = re.compile(rf"^({TYPES})(\([a-z0-9][a-z0-9._/-]*\))?!?: (\S.*)$")
VI = re.compile("[\u00e0\u00e1\u1ea3\u00e3\u1ea1\u0103\u1eb1\u1eaf\u1eb3\u1eb5\u1eb7\u00e2\u1ea7\u1ea5\u1ea9\u1eab\u1ead\u00e8\u00e9\u1ebb\u1ebd\u1eb9\u00ea\u1ec1\u1ebf\u1ec3\u1ec5\u1ec7\u00ec\u00ed\u1ec9\u0129\u1ecb\u00f2\u00f3\u1ecf\u00f5\u1ecd\u00f4\u1ed3\u1ed1\u1ed5\u1ed7\u1ed9\u01a1\u1edd\u1edb\u1edf\u1ee1\u1ee3\u00f9\u00fa\u1ee7\u0169\u1ee5\u01b0\u1eeb\u1ee9\u1eed\u1eef\u1ef1\u1ef3\u00fd\u1ef7\u1ef9\u1ef5\u0111]", re.I)  # Vietnamese letters with diacritics, as \u escapes
# Attribution = a trailer or a "made by an agent" phrase. The bare words claude/hermes are NOT matched,
# so an honest message such as "docs: add CLAUDE.md import" passes (local change; upstream copy matches bare words).
ATTRIB = re.compile(
    r"co-authored-by"
    r"|generated (by|with)\b[^\n]{0,40}(claude|hermes|anthropic|codex|gemini|chatgpt|copilot|cursor|\bai\b)"
    r"|(written|authored|made|created|committed) (by|with) (claude|hermes|anthropic|codex|gemini|chatgpt|copilot)"
    r"|noreply@anthropic\.com|🤖",
    re.I,
)
BODY_SECTIONS = ["Summary", "Changes", "Verification", "Not verified"]


def check_subject(s, label, allow_suffix=False):
    errs = []
    m = SUBJECT.match(s)
    if not m:
        errs.append(f"{label}: not `type(scope): description` (types: {TYPES.replace('|', ', ')})")
    else:
        d = m.group(3)
        if d[0].isupper():
            errs.append(f"{label}: description must start lowercase")
        if d.endswith("."):
            errs.append(f"{label}: no trailing period")
        if re.match(r"(added|fixed|updated|removed|changed|adds|fixes|updates|removes)\b", d, re.I):
            errs.append(f"{label}: use the imperative mood (add, fix, update), not past/3rd person")
    limit = 72
    core = re.sub(r"\s\[[\w./-]+\]$", "", s) if allow_suffix else s  # PR sets may end in ' [base]'
    if len(core) > limit:
        errs.append(f"{label}: {len(core)} chars > {limit}; move the detail into the body")
    if VI.search(s):
        errs.append(f"{label}: Vietnamese diacritics (must be English)")
    return errs


def check_commit(msg, label):
    lines = msg.rstrip("\n").split("\n")
    errs = check_subject(lines[0], f"{label} subject")
    if len(lines) > 1 and lines[1].strip():
        errs.append(f"{label}: blank line required between subject and body")
    for i, l in enumerate(lines[2:], 3):
        if len(l) > 72 and not re.match(r"\s*(https?://|[-*] .*https?://)", l):
            errs.append(f"{label}: body line {i} is {len(l)} chars > 72")
            break
    if VI.search(msg):
        errs.append(f"{label}: Vietnamese diacritics in message")
    if ATTRIB.search(msg):
        errs.append(f"{label}: agent attribution / Co-authored-by trailer")
    return errs


def check_pr_body(body, label):
    errs = []
    if VI.search(body):
        errs.append(f"{label}: Vietnamese diacritics in body (quote data identifiers only; check by hand)")
    if ATTRIB.search(body):
        errs.append(f"{label}: agent attribution in body")
    for h in BODY_SECTIONS:
        if not re.search(rf"^#+\s*{h}\b", body, re.M | re.I):
            errs.append(f"{label}: missing `## {h}` section")
    return errs


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--range"); ap.add_argument("--title"); ap.add_argument("--pr")
    ap.add_argument("--repo"); ap.add_argument("--msg-file"); ap.add_argument("--repo-dir", default=".")
    a = ap.parse_args()
    errs, n, asked = [], 0, False
    if a.range:
        asked = True
        r = subprocess.run(["git", "-C", a.repo_dir, "log", "--no-merges", "--format=%H%x00%B%x01", a.range],
                           capture_output=True, text=True)
        if r.returncode != 0:  # bad ref / not a repo: fail loudly, never pass silently
            print(f"git log {a.range} failed: {r.stderr.strip()}", file=sys.stderr)
            sys.exit(2)
        for rec in r.stdout.split("\x01"):
            rec = rec.strip("\n")
            if not rec:  # git leaves a bare "\n" after the last separator: not a commit
                continue
            h, _, body = rec.partition("\x00")
            n += 1
            errs += check_commit(body, h[:9])
    if a.title:
        asked = True
        n += 1
        errs += check_subject(a.title, "title", allow_suffix=True)
    if a.msg_file:
        asked = True
        n += 1
        txt = "".join(l for l in open(a.msg_file) if not l.startswith("#"))
        errs += check_commit(txt, "commit message")
    if a.pr:
        asked = True
        cmd = ["gh", "pr", "view", a.pr, "--json", "title,body"] + (["--repo", a.repo] if a.repo else [])
        d = json.loads(subprocess.run(cmd, capture_output=True, text=True, check=True, cwd=a.repo_dir).stdout)
        n += 1
        errs += check_subject(d["title"], f"PR #{a.pr} title", allow_suffix=True)
        errs += check_pr_body(d["body"] or "", f"PR #{a.pr} body")
    if not asked:
        ap.error("give --range, --title, --pr or --msg-file")
    print("\n".join(errs) if errs else f"OK ({n} checked)")
    sys.exit(1 if errs else 0)


if __name__ == "__main__":
    main()
