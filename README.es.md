<div align="center">
<img src="fastlane/metadata/android/en-US/images/featureGraphic.png" alt="SKADA OS">
<h1>SKADA OS</h1>
<b>Un launcher gratuito, sin anuncios y de código abierto para la pantalla Android de tu coche.</b>
<br><br>
<img src="https://img.shields.io/badge/Android-4.1%2B-3DDC84?logo=android&logoColor=white">
<a href="LICENSE"><img src="https://img.shields.io/github/license/KGBRecord/SKADA_OS?label=licencia"></a>
<br><br>
<a href="README.md">English</a> · <b>Español</b> · <a href="https://skada.kgb-record.cloud/">skada.kgb-record.cloud</a>
</div>

---

> [!IMPORTANT]
> **Estado del proyecto.** SKADA OS es un fork de [StradaOS](https://github.com/lordnordic-debug/StradaOS) 2.43.0, con otra marca y en cambio activo. **Aún no hay una versión estable** y **no se ha probado en una pantalla de coche real**. Se publica una compilación de prueba; trátala como tal.

## Qué es

Un launcher (pantalla de inicio) para pantallas de coche con Android. Se instala como cualquier app, **sin flashear y sin tocar el sistema**. Si lo quitas, la pantalla vuelve a como estaba. Funciona desde Android 4.1, así que también sirve en equipos viejos cuya caja dice una versión más nueva que la que corre por dentro.

<p align="center">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" width="49%">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" width="49%">
</p>
<p align="center"><sub>Las capturas son de StradaOS 2.43 (upstream). El aspecto de SKADA OS aún no está en la app (ver <a href="#hoja-de-ruta">Hoja de ruta</a>).</sub></p>

## Funciones

**Pantalla de inicio**
- Mapa en vivo y **mapa sin conexión** (OpenStreetMap, descargado desde la app), con navegación giro a giro opcional y avisos por voz. La navegación viene apagada.
- Botones de Android Auto y CarPlay. Abren la app de tu pantalla, o [Open Headunit](https://github.com/andreknieriem/headunit-revived) por USB.
- Pista en reproducción (título, artista, tiempo) desde Bluetooth o una app de música, con controles grandes.
- Velocímetro, clima ([Open-Meteo](https://open-meteo.com)), reloj y recordatorio de cambio de aceite.
- Una foto de tu vehículo en su propio marco.
- Panel **OBD-II** opcional con un ELM327 (Bluetooth clásico, Wi-Fi o USB): valores en vivo, códigos de falla explicados sin conexión, gráficas y alertas por voz. Viene apagado.

**Aspecto y distribución**
- Temas: Clásico, **Aurora** y **Cobalto** son gratis. **Faro**, **Carbono**, **Premium Cards** y **Sport Cockpit** se desbloquean con una donación al autor original (mecanismo heredado, ver [Donaciones](#donaciones)). Cada tema tiene versión oscura y clara.
- La barra de botones puede ser normal, compacta o lateral. Cada botón abre la app o función que elijas.
- Modo claro, oscuro o automático (por horario, amanecer y atardecer, o el del sistema).

**Ajuste**
- 13 idiomas: español, inglés, portugués, francés, italiano, alemán, malayo, árabe, turco, chino, húngaro, polaco y ruso. km/h o mph.
- Avisos de versión nueva con código QR. Se pueden apagar en *Ajustes → Acerca de*.

## Instalación

Aún no hay versión estable. La última **compilación de prueba** es el [pre-release `prueba`](https://github.com/KGBRecord/SKADA_OS/releases/tag/prueba), una versión debug. No se recompila mientras la CI esté apagada, así que puede ir por detrás de `main`.

1. Descarga `SKADA-prueba.apk` y cópialo a la pantalla (a la memoria interna, no a la USB).
2. Permite **Orígenes desconocidos** en los ajustes del sistema e instálalo.
3. Pulsa **Inicio**, elige **SKADA OS** y **Siempre**. Un asistente guía el resto.

Se instala **junto a** una versión normal: paquete `cloud.kgb_record.skada.debug`, nombre *SKADA OS Prueba*.

**Android Auto en pantallas que no lo tienen:** instala [Open Headunit](https://github.com/andreknieriem/headunit-revived/releases), conecta el celular por USB y toca **Android Auto**.

## Compatibilidad

| Mínimo | Reportado por upstream para StradaOS 2.43 |
|---|---|
| Android 4.1 (API 16), pantalla horizontal | Android 4.2 (Autochips AC8227, 1024×600), Android 10, Android 17 |

Esos resultados son de upstream. **Los mantenedores no han ejecutado SKADA OS en una pantalla de coche ni en un emulador.** Si lo pruebas, abre un [issue](https://github.com/KGBRecord/SKADA_OS/issues) con el modelo de tu pantalla y la versión de Android.

## Hoja de ruta

- **Nuevo aspecto.** Un diseño redondeado de cristal esmerilado (tema «Dusk») y una animación de arranque con la marca roja de KGB Record están hechos como maqueta HTML. **No** están en la app todavía y se portarán al código Java cuando se apruebe el diseño.
- Publicar versiones firmadas. La CI está apagada en los ajustes del repositorio por ahora y GitHub Pages se quitó: el código del sitio en `site/` no se publica.
- Probar en hardware real.

## Compilar desde el código

Necesitas JDK 21 (se incluye un `.java-version` para [jenv](https://github.com/jenv/jenv)), el SDK de Android con la plataforma 35 y build-tools 35. Gradle viene con el wrapper.

```bash
echo "sdk.dir=/ruta/al/android-sdk" > local.properties   # ignorado por git
./gradlew --no-daemon assembleDebug
# app/build/outputs/apk/debug/SKADA-<versión>-prueba.apk

python3 .github/scripts/i18n_check.py .                  # consistencia de traducciones
```

Compilar bien solo demuestra que compila. Las pruebas en emulador son workflows de GitHub Actions, apagados por ahora. La firma de release lee `SKADA_KEYSTORE`, `SKADA_KEYSTORE_PASSWORD`, `SKADA_KEY_ALIAS` y `SKADA_KEY_PASSWORD`; sin ellas el release queda sin firmar.

- **Paquete** `cloud.kgb_record.skada` · **minSdk** 16 · **targetSdk** 28 · **compileSdk** 35
- Java 8 de nivel de fuente: sin lambdas, sin `java.util.Objects`, sin `StandardCharsets`. Cualquier API más nueva va detrás de `Build.VERSION.SDK_INT`. Sin Google Play Services, para que siga instalable desde F-Droid.
- La interfaz se dibuja por código en una «mesa» de 1024×600 que se escala (`Main.place()`).
- Los textos se escriben en español en el código. Las traducciones son `app/src/main/assets/i18n/<idioma>.txt`, una línea `español<TAB>traducción`. Deja iguales los marcadores (`{}`, `%s`, `%d`, `\n`, `{z}/{x}/{y}`).

```
app/src/main/java/cloud/kgb_record/skada/   todo el Java (Main.java es la pantalla de inicio, ajustes y diálogos)
app/src/main/assets/i18n/                   traducciones
app/src/legacy, app/src/hiddenapi/          stubs de Android 4.x, compilados en un jar
site/                                       código del sitio web (no publicado)
.github/                                    CI y scripts de pruebas en emulador
```

Contribuir: mira [CONTRIBUTING.md](CONTRIBUTING.md) (hoy en español, con una sección en inglés para traducciones).

## Preguntas frecuentes

<details><summary><b>¿Por qué «OS» si no es un sistema operativo?</b></summary>
Significa <i>Open Source</i>. SKADA OS es un launcher: no reemplaza Android, cambia lo que muestra la pantalla del coche.
</details>

<details><summary><b>Al encender sale el menú de fábrica, no SKADA OS</b></summary>
Pon SKADA OS como app de inicio en <b>Ajustes → Sistema → Pantalla de inicio</b>. Si el equipo siempre vuelve a su menú, activa ahí <b>Abrir SKADA OS al encender</b>.
</details>

<details><summary><b>No hay carátula con la música por Bluetooth</b></summary>
El Bluetooth solo envía título, artista y tiempo. La carátula aparece con Android Auto y con apps de música instaladas en la pantalla.
</details>

<details><summary><b>La música por Bluetooth se corta</b></summary>
Sal de la app de Bluetooth con <b>Inicio</b>, no con Atrás, y revisa <b>Ajustes → Música → Audio Bluetooth</b>.
</details>

<details><summary><b>El mapa no carga o no sale mi posición</b></summary>
El mapa en vivo necesita internet; el mapa sin conexión no. Si dice «Sin señal GPS», revisa la antena GPS del equipo. Mantén pulsado el mapa para ver el diagnóstico.
</details>

<details><summary><b>¿Cómo dejo de usarlo?</b></summary>
Vuelve al menú de fábrica o desinstálalo en <b>Ajustes → Sistema</b>. Si la pantalla se pone negra, reiníciala (botón <b>RES</b>, o apaga y enciende el coche).
</details>

## Privacidad

Sin cuentas, sin anuncios, sin analíticas. La ubicación se usa en el equipo; los mapas, el clima y las funciones opcionales contactan los servicios que figuran en [PRIVACY.md](PRIVACY.md).

## Donaciones

Los enlaces de Ko-fi y GitHub Sponsors y el mecanismo de desbloqueo de temas que aún aparecen en la app y en algunos archivos son **heredados de StradaOS y van a su autor, no a KGB Record**. SKADA OS no tiene un canal de pago propio. Si te sirvió, una ⭐ en este repositorio se agradece.

## Licencia y créditos

[GNU GPL v3.0](LICENSE).

SKADA OS es un fork de [StradaOS](https://github.com/lordnordic-debug/StradaOS) de lordnordic-debug y sus colaboradores (nothanks91, mryusufcan, imccyu, 9M2PJU, MartinDean07, darlo-Pl, Jaacern, gugezhushou789-dotcom). Todo el mérito del launcher original es suyo. Este fork lo mantiene KGB Record y no está afiliado al proyecto original.

Terceros: mapas © [colaboradores de OpenStreetMap](https://www.openstreetmap.org/copyright), OpenTopoMap y Esri; el mapa sin conexión usa un lector adaptado de [mapsforge](https://github.com/mapsforge/mapsforge) (LGPL-3.0) y archivos de [download.mapsforge.org](https://download.mapsforge.org/); clima de [Open-Meteo](https://open-meteo.com); Android Auto mediante [Open Headunit](https://github.com/andreknieriem/headunit-revived) (GPL-3.0); códigos QR de [Project Nayuki](https://github.com/nayuki/QR-Code-generator) (MIT); iconos de [Material Symbols](https://fonts.google.com/icons) (Apache 2.0).

SKADA OS no está afiliado a Google, Apple ni a ningún fabricante. *Android Auto* es marca de Google LLC y *CarPlay* de Apple Inc. No lo manejes mientras conduces.
