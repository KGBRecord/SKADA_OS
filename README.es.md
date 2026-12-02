<!--
  README de SKADA OS.

  IMÁGENES POR PONER: busca "TODO-IMG". Guarda los archivos en .github/readme/ (no en docs/, que es historia del upstream)
  y cambia cada marcador por el archivo real. Mantén README.md en paralelo.
    TODO-IMG banner      1280x640   banner de SKADA OS (el de fastlane/ sigue siendo el de StradaOS)
    TODO-IMG home-night  1600x900   Inicio, noche
    TODO-IMG home-day    1600x900   Inicio, día
    TODO-IMG apps        1600x900   Todas las apps
    TODO-IMG settings    1600x900   Ajustes
    TODO-IMG boot        gif/webm   Animación de arranque con la marca roja de KGB Record
-->

<p align="center">
  <!-- TODO-IMG banner: <img src=".github/readme/banner.png" alt="SKADA OS" width="720"> -->
</p>

<h1 align="center">SKADA OS</h1>

<p align="center">
  Un launcher para la pantalla Android de tu coche.<br>
  Gratis, sin anuncios, código abierto. Android 4.1 en adelante.
</p>

<p align="center">
  <a href="LICENSE">GPL-3.0</a> ·
  <a href="#estado">Estado</a> ·
  <a href="#instalar">Instalar</a> ·
  <a href="#compilar">Compilar</a> ·
  <a href="README.md">English</a>
</p>

---

## Estado

| Punto | Ahora |
|---|---|
| Etapa | **Pre-alfa.** Fork de [StradaOS](https://github.com/lordnordic-debug/StradaOS) 2.43.0, con otro nombre. El aspecto nuevo aún no está en la app. |
| Versiones | Ninguna. Una compilación de prueba: el pre-release [`prueba`](https://github.com/KGBRecord/SKADA_OS/releases/tag/prueba). |
| Probado en | Nada todavía. Los mantenedores no han usado ni una pantalla de coche ni un emulador. |
| CI | Apagada por ahora. |
| Sitio web | Ninguno. `site/` es solo código fuente. |

## Vista previa

<!-- TODO-IMG: cambia este bloque por las capturas reales -->

| Inicio, noche | Inicio, día |
|---|---|
| _captura pendiente_ | _captura pendiente_ |

| Todas las apps | Ajustes |
|---|---|
| _captura pendiente_ | _captura pendiente_ |

El diseño objetivo es plano y mate, redondeado, sin cristal. Existe como maqueta HTML y no se ha pasado al código Android. Ver [Hoja de ruta](#hoja-de-ruta).

## Qué trae

| Área | Incluye |
|---|---|
| Inicio | Pista en reproducción con controles grandes, reloj, clima, velocímetro, recordatorio de cambio de aceite, foto de tu coche |
| Mapa | Mapa en vivo y sin conexión (OpenStreetMap), navegación por voz opcional (apagada por defecto) |
| Enlace con el celular | Botones de Android Auto y CarPlay, con la app de tu pantalla o con [Open Headunit](https://github.com/andreknieriem/headunit-revived) |
| Datos del coche | Panel OBD-II opcional con un ELM327 por Bluetooth, Wi-Fi o USB (apagado por defecto) |
| Temas | Clásico, Aurora y Cobalto son gratis. Otros cuatro se desbloquean con una donación al autor original, ver [Donaciones](#donaciones) |
| Distribución | Barra de botones normal, compacta o lateral. Cada botón abre la app que elijas |
| Modos | Claro, oscuro o automático |
| Idiomas | 13: es, en, pt, fr, it, de, ms, ar, tr, zh, hu, pl, ru. km/h o mph |

## Instalar

> [!WARNING]
> Compilación de prueba, no una versión estable. No se ha ejecutado en una pantalla de coche real.

1. Descarga `SKADA-prueba.apk` del [pre-release `prueba`](https://github.com/KGBRecord/SKADA_OS/releases/tag/prueba). Puede ir por detrás de `main` mientras la CI esté apagada.
2. Cópialo a la memoria interna de la pantalla. Permite **Orígenes desconocidos**. Instala.
3. Pulsa **Inicio**, elige **SKADA OS** y luego **Siempre**.

Se instala junto a una versión normal: paquete `cloud.kgb_record.skada.debug`, nombre *SKADA OS Prueba*. Para volver atrás usa **Ajustes → Sistema** en la app, o desinstálala.

Reportado por upstream para StradaOS 2.43 (no para SKADA OS): Android 4.2 en un Autochips AC8227 a 1024×600, Android 10 y Android 17. El mínimo es Android 4.1, horizontal. Si lo pruebas, abre un [issue](https://github.com/KGBRecord/SKADA_OS/issues) con el modelo de la pantalla y la versión de Android.

## Hoja de ruta

- [x] Fork de StradaOS, renombrado a SKADA OS, paquete nuevo `cloud.kgb_record.skada`
- [x] La compilación debug funciona (JDK 21)
- [ ] Aprobar el diseño nuevo (redondeado, plano, mate; noche y día; horizontal, vertical, cuadrado)
- [ ] Pasar el diseño y la animación de arranque con la marca roja de KGB Record al código Java
- [ ] Ejecutarlo en una pantalla de coche real
- [ ] Volver a encender la CI y publicar una versión firmada

## Compilar

```bash
# una vez: indica a Gradle dónde está el SDK de Android (archivo ignorado por git)
echo "sdk.dir=/ruta/al/android-sdk" > local.properties

# compilar; el APK queda en app/build/outputs/apk/debug/
./gradlew --no-daemon assembleDebug

# revisar traducciones
python3 .github/scripts/i18n_check.py .
```

Necesita JDK 21 (`.java-version` para [jenv](https://github.com/jenv/jenv)) y el SDK de Android con plataforma 35 y build-tools 35. Que compile bien solo demuestra eso. La firma de release lee `SKADA_KEYSTORE`, `SKADA_KEYSTORE_PASSWORD`, `SKADA_KEY_ALIAS`, `SKADA_KEY_PASSWORD`; sin ellas el release queda sin firmar.

| Ajuste | Valor |
|---|---|
| Paquete | `cloud.kgb_record.skada` |
| SDK | min 16 · target 28 · compile 35 |
| Lenguaje | Java 8: sin lambdas, sin `java.util.Objects`, sin `StandardCharsets`. Las APIs nuevas van detrás de `Build.VERSION.SDK_INT` |
| Dependencias | Sin Google Play Services, para que siga instalable desde F-Droid |
| Interfaz | Dibujada por código en una «mesa» de 1024×600 que se escala (`Main.place()`) |
| Textos | Escritos en español en el código. Traducciones en `app/src/main/assets/i18n/<idioma>.txt`, una línea `español<TAB>traducción`. Deja iguales `{}`, `%s`, `%d`, `\n`, `{z}/{x}/{y}` |

```
app/src/main/java/cloud/kgb_record/skada/   todo el Java (Main.java: inicio, ajustes, diálogos)
app/src/main/assets/i18n/                   traducciones
app/src/legacy/  app/src/hiddenapi/         stubs de Android 4.x
site/                                       código del sitio web, sin publicar
.github/                                    workflows de CI y scripts de prueba
AGENTS.md  .agents/skills/                  reglas para agentes de código
```

Contribuir: [CONTRIBUTING.md](CONTRIBUTING.md) (en español, con una sección en inglés para traducciones).

## Privacidad

Sin cuentas, sin anuncios, sin analíticas. La ubicación se queda en el equipo. Los mapas, el clima y las funciones opcionales llaman a los servicios que figuran en [PRIVACY.md](PRIVACY.md).

## Donaciones

Los enlaces de Ko-fi y GitHub Sponsors y el mecanismo de desbloqueo de temas de la app son **heredados de StradaOS y pagan a su autor, no a KGB Record**. SKADA OS no tiene un canal de pago. Una ⭐ en este repo se agradece.

## Licencia y créditos

[GPL-3.0](LICENSE). Fork de [StradaOS](https://github.com/lordnordic-debug/StradaOS) de lordnordic-debug y sus colaboradores: nothanks91, mryusufcan, imccyu, 9M2PJU, MartinDean07, darlo-Pl, Jaacern, gugezhushou789-dotcom. Lo mantiene KGB Record, sin afiliación con el upstream.

Mapas © [colaboradores de OpenStreetMap](https://www.openstreetmap.org/copyright), OpenTopoMap, Esri · lector sin conexión adaptado de [mapsforge](https://github.com/mapsforge/mapsforge) (LGPL-3.0) · clima de [Open-Meteo](https://open-meteo.com) · [Open Headunit](https://github.com/andreknieriem/headunit-revived) (GPL-3.0) · QR de [Project Nayuki](https://github.com/nayuki/QR-Code-generator) (MIT) · iconos de [Material Symbols](https://fonts.google.com/icons) (Apache 2.0).

Sin afiliación con Google, Apple ni ninguna marca de coches. *Android Auto* es marca de Google LLC y *CarPlay* de Apple Inc. No lo uses mientras conduces.
