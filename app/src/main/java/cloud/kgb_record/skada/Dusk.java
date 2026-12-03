package cloud.kgb_record.skada;

import android.graphics.Bitmap;
import android.view.View;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.Path;
import android.graphics.Shader;

/**
 * Aspecto «Dusk» de SKADA OS: superficies planas y opacas con esquinas redondeadas, sobre una escena de atardecer
 * (cielo y tres cordilleras) pintada en código. La escena se dibuja una sola vez a media resolución y se guarda, así
 * no cuesta nada al dibujar cada cuadro; no hay desenfoques ni transparencias en las tarjetas.
 *
 * Los colores salen de los tokens del diseño (Open Design, proyecto skada-os); aquí van ya convertidos a sRGB.
 */
final class Dusk {
    private Dusk() { }

    /** Acento del diseño: periwinkle claro de noche (texto oscuro encima) e índigo profundo de día (texto blanco). */
    static final int ACCENT = 0xFFA0B0F4;
    static final int ACCENT_DAY = 0xFF4756B8;
    static final int INK_ON_ACCENT = 0xFF0F1223;

    /** Color del texto o ícono sobre un fondo de acento: oscuro si el acento es claro, blanco si es oscuro. */
    static int onAccent(int c) {
        double r = ((c >> 16) & 255) / 255.0, g = ((c >> 8) & 255) / 255.0, b = (c & 255) / 255.0;
        double l = 0.2126 * lin(r) + 0.7152 * lin(g) + 0.0722 * lin(b);
        return l > 0.30 ? INK_ON_ACCENT : 0xFFFFFFFF;
    }
    private static double lin(double c) { return c <= 0.04045 ? c / 12.92 : Math.pow((c + 0.055) / 1.055, 2.4); }

    // cielo, de arriba abajo (paradas en 0, .38, .66, .82 y 1)
    private static final int[] SKY_NIGHT = {0xFF081328, 0xFF152946, 0xFF284A6C, 0xFFE3A165, 0xFF232E42};
    private static final int[] SKY_DAY = {0xFFC2DBF1, 0xFFF3E6D2, 0xFFFCECD9};
    // el brillo cálido cae entre 0.55 y 0.74 del alto: ahí se asoma por las separaciones entre tarjetas
    private static final float[] STOP_NIGHT = {0f, 0.26f, 0.50f, 0.72f, 1f};
    private static final float[] STOP_DAY = {0f, 0.70f, 1f};
    private static final int[] RIDGE_NIGHT = {0xFF171D37, 0xFF0D1226, 0xFF050815};
    private static final int[] RIDGE_DAY = {0xFFC6D2E2, 0xFFB8C5D8, 0xFFABB8CE};
    // alturas de cada cordillera (fracción del alto) en x = 0, 14, 30, 47, 63, 80 y 100 %
    private static final float[][] RIDGE_Y = {
        {0.62f, 0.56f, 0.63f, 0.54f, 0.60f, 0.52f, 0.58f},
        {0.72f, 0.68f, 0.74f, 0.66f, 0.73f, 0.67f, 0.71f},
        {0.84f, 0.80f, 0.86f, 0.79f, 0.85f, 0.81f, 0.84f}};
    private static final float[] RIDGE_X = {0f, 0.14f, 0.30f, 0.47f, 0.63f, 0.80f, 1f};

    private static Bitmap cache;
    private static String cacheKey;

    /** La escena para una pantalla de w×h px, en modo claro u oscuro. Se guarda hasta que cambie el tamaño o el modo. */
    static Bitmap scene(int w, int h, boolean light) {
        int bw = Math.max(64, w / 2), bh = Math.max(64, h / 2);
        String key = bw + "x" + bh + ":" + light;
        if (cache != null && !cache.isRecycled() && key.equals(cacheKey)) return cache;
        Bitmap b;
        try {
            b = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888);
        } catch (Throwable e) {   // poca memoria: un color liso
            b = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            b.eraseColor(light ? SKY_DAY[1] : SKY_NIGHT[1]);
            return b;
        }
        paint(new Canvas(b), bw, bh, light);
        cache = b;
        cacheKey = key;
        return b;
    }

    static void paint(Canvas c, float w, float h, boolean light) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
        p.setStyle(Paint.Style.FILL);
        p.setShader(new LinearGradient(0, 0, 0, h, light ? SKY_DAY : SKY_NIGHT, light ? STOP_DAY : STOP_NIGHT, Shader.TileMode.CLAMP));
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);
        int[] rc = light ? RIDGE_DAY : RIDGE_NIGHT;
        Path path = new Path();
        for (int r = 0; r < 3; r++) {
            path.reset();
            path.moveTo(0, h * RIDGE_Y[r][0]);
            for (int i = 1; i < RIDGE_X.length; i++) path.lineTo(w * RIDGE_X[i], h * RIDGE_Y[r][i]);
            path.lineTo(w, h);
            path.lineTo(0, h);
            path.close();
            p.setColor(rc[r]);
            c.drawPath(path, p);
        }
    }

    /** Tamaño mínimo del texto en el escritorio de 1024×600: en un coche se lee de lejos, y 10–11 px no se ven. */
    static float textSize(float size) { return size < 12f ? 12f : size; }


    private static Typeface text, bold, light;
    private static boolean fontsTried;

    /** Wix Madefor, la tipografía del diseño (licencia OFL, en assets/fonts). Si no carga, queda la del sistema. */
    static void loadFonts(android.content.Context c) {
        if (fontsTried) return;
        fontsTried = true;
        try {
            text = Typeface.createFromAsset(c.getAssets(), "fonts/WixMadeforText-Regular.ttf");
            bold = Typeface.createFromAsset(c.getAssets(), "fonts/WixMadeforText-SemiBold.ttf");
            light = Typeface.createFromAsset(c.getAssets(), "fonts/WixMadeforDisplay-Regular.ttf");
            android.util.Log.i("SKADA", "fuentes Wix Madefor cargadas");
        } catch (Throwable e) {
            text = bold = light = null;
            android.util.Log.w("SKADA", "no se pudieron cargar las fuentes Wix Madefor: " + e);
        }
    }

    /** kind: 0 normal, 1 medio o negrita, 2 fino (números grandes). null = usa la del sistema. */
    static Typeface font(int kind) { return kind == 1 ? bold : kind == 2 ? light : text; }

    /** Esquinas: lo pequeño (puntos, barras) queda como estaba; lo demás se redondea un 30 % más que antes. */
    static float radius(float r) { return r < 8f ? r : r * 1.3f; }

    // ───────────────────────── vistas propias del inicio Dusk ─────────────────────────

    /** Íconos de trazo del diseño que no existen como imagen: volumen, video y el logo KGB. */
    static final class Glyph extends View {
        static final int VOLUME = 1, VIDEO = 2, LOGO = 3, PHONE = 4, APPS = 5;
        private final int type;
        private int color;
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path = new Path();
        private static final float[] KGB = {6.00f, 81.81f, 150.20f, 186.09f, 113.09f, 84.22f, 205.52f, 18.09f, 109.47f, 18.09f,
            91.26f, 33.97f, 154.93f, 33.97f, 111.63f, 65.09f, 72.38f, 65.09f, 55.37f, 80.96f, 94.13f, 80.96f, 115.37f, 140.91f,
            31.59f, 79.55f, 90.68f, 20.47f, 82.23f, 6.00f};

        Glyph(android.content.Context c, int type, int color) {
            super(c);
            this.type = type;
            this.color = color;
            p.setStrokeCap(Paint.Cap.ROUND);
            p.setStrokeJoin(Paint.Join.ROUND);
        }

        @Override protected void onDraw(Canvas c) {
            float w = getWidth(), h = getHeight();
            if (w <= 0 || h <= 0) return;
            p.setColor(color);
            if (type == LOGO) {
                float sc = Math.min(w / 199.52f, h / 180.09f);
                c.save();
                c.translate((w - 199.52f * sc) / 2f - 6f * sc, (h - 180.09f * sc) / 2f - 6f * sc);
                c.scale(sc, sc);
                path.reset();
                path.moveTo(KGB[0], KGB[1]);
                for (int i = 2; i < KGB.length; i += 2) path.lineTo(KGB[i], KGB[i + 1]);
                path.close();
                p.setStyle(Paint.Style.FILL);
                c.drawPath(path, p);
                c.restore();
                return;
            }
            float sz = Math.min(w, h);
            c.save();
            c.translate((w - sz) / 2f, (h - sz) / 2f);
            c.scale(sz / 24f, sz / 24f);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(1.9f);
            path.reset();
            if (type == PHONE) {
                path.moveTo(6.5f, 3.5f); path.lineTo(9.8f, 3.5f); path.lineTo(11f, 8f); path.lineTo(8.6f, 9.8f);
                path.cubicTo(9.9f, 12.4f, 11.6f, 14.1f, 14.2f, 15.4f); path.lineTo(16f, 13f); path.lineTo(20.5f, 14.2f);
                path.lineTo(20.5f, 17.5f); path.cubicTo(20.5f, 19f, 19.3f, 20.2f, 17.8f, 20.2f);
                path.cubicTo(10.4f, 19.8f, 4.2f, 13.6f, 3.8f, 6.2f); path.cubicTo(3.8f, 4.7f, 5f, 3.5f, 6.5f, 3.5f); path.close();
                c.drawPath(path, p);
            } else if (type == APPS) {
                android.graphics.RectF q = new android.graphics.RectF();
                float[] o = {4f, 14f};
                for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) { q.set(o[i], o[j], o[i] + 6f, o[j] + 6f); c.drawRoundRect(q, 1.8f, 1.8f, p); }
            } else if (type == VOLUME) {
                path.moveTo(4, 9); path.lineTo(4, 15); path.lineTo(8, 15); path.lineTo(13, 19); path.lineTo(13, 5); path.lineTo(8, 9); path.close();
                c.drawPath(path, p);
                c.drawArc(new android.graphics.RectF(12, 8, 20, 16), -50, 100, false, p);
            } else {
                c.drawRoundRect(new android.graphics.RectF(3, 6, 16, 18), 2.5f, 2.5f, p);
                path.moveTo(16, 10.5f); path.lineTo(21, 7); path.lineTo(21, 17); path.lineTo(16, 13.5f);
                c.drawPath(path, p);
            }
            c.restore();
        }
    }

    /** Barra deslizable del diseño: pista redonda, relleno de acento y pulgar blanco. Se arrastra con el dedo. */
    static final class Slider extends View {
        interface Change { void on(float v); }
        private final float s;
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final android.graphics.RectF r = new android.graphics.RectF();
        private float v;
        private int fill, track;
        private Change cb;

        Slider(android.content.Context c, float s, int fill, int track, Change cb) {
            super(c);
            this.s = s;
            this.fill = fill;
            this.track = track;
            this.cb = cb;
        }

        void setCallback(Change c) { cb = c; }
        void setValue(float x) { v = Math.max(0f, Math.min(1f, x)); invalidate(); }
        float value() { return v; }

        @Override protected void onDraw(Canvas c) {
            float w = getWidth(), h = getHeight(), th = 10 * s, tr = 13 * s, cy = h / 2f;
            float x0 = tr, x1 = w - tr, x = x0 + (x1 - x0) * v;
            p.setStyle(Paint.Style.FILL);
            p.setColor(track);
            r.set(x0 - tr * 0.4f, cy - th / 2, x1 + tr * 0.4f, cy + th / 2);
            c.drawRoundRect(r, th / 2, th / 2, p);
            p.setColor(fill);
            r.set(x0 - tr * 0.4f, cy - th / 2, x, cy + th / 2);
            c.drawRoundRect(r, th / 2, th / 2, p);
            p.setColor(0x33000000);
            c.drawCircle(x, cy + 1.5f * s, tr, p);
            p.setColor(0xFFFFFFFF);
            c.drawCircle(x, cy, tr, p);
            p.setStyle(Paint.Style.STROKE);   // aro fino: el pulgar blanco se ve también sobre una tarjeta clara
            p.setStrokeWidth(Math.max(1f, 1.5f * s));
            p.setColor(fill);
            c.drawCircle(x, cy, tr - p.getStrokeWidth() / 2f, p);
            p.setStyle(Paint.Style.FILL);
        }

        @Override public boolean onTouchEvent(android.view.MotionEvent e) {
            int a = e.getActionMasked();
            if (a == android.view.MotionEvent.ACTION_DOWN && getParent() != null) getParent().requestDisallowInterceptTouchEvent(true);
            if (a == android.view.MotionEvent.ACTION_DOWN || a == android.view.MotionEvent.ACTION_MOVE || a == android.view.MotionEvent.ACTION_UP) {
                float tr = 13 * s, w = getWidth();
                setValue((e.getX() - tr) / Math.max(1f, w - 2 * tr));
                if (cb != null) cb.on(v);
            }
            return true;
        }
    }
}
