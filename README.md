# 🎞️ SlideCapture

**Automatización inteligente de capturas de diapositivas mediante detección de cambios visuales en pantalla.**

SlideCapture es una aplicación desarrollada en Java que permite seleccionar un área específica de la pantalla y capturar automáticamente las diapositivas cuando detecta un cambio visual.

El objetivo es facilitar la recopilación de diapositivas durante clases, exposiciones y presentaciones, sin necesidad de realizar capturas manuales ni depender de la interacción del usuario.

---

## ✨ Características principales

- 🖥️ **Selección de área:** permite delimitar la región de la pantalla que contiene la presentación.
- 🔍 **Detección de cambios visuales:** compara imágenes mediante análisis de píxeles para identificar cambios entre diapositivas.
- ⏳ **Validación de estabilidad:** espera a que la nueva imagen permanezca estable antes de guardarla.
- 📸 **Captura automática:** registra únicamente las diapositivas que presentan cambios relevantes.
- 💾 **Almacenamiento organizado:** guarda las capturas en formato PNG y las numera automáticamente.
- 🎮 **Control de captura:** permite iniciar, pausar, reanudar y detener el proceso.
- 🪟 **Interfaz gráfica:** incluye una ventana de control que puede minimizarse durante las presentaciones.

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| ☕ Java | Lenguaje de programación |
| Swing | Interfaz gráfica |
| AWT Robot | Captura de pantalla |
| BufferedImage | Procesamiento de imágenes |
| ImageIO | Almacenamiento de imágenes |
| ScheduledExecutorService | Ejecución periódica de capturas |

## ⚙️ ¿Cómo funciona?

El funcionamiento de SlideCapture se divide en cinco etapas:

1. **Selección de región:** el usuario selecciona el área de la pantalla donde se muestran las diapositivas.
2. **Captura periódica:** la aplicación obtiene imágenes de la región seleccionada cada segundo.
3. **Comparación visual:** analiza las diferencias entre la imagen actual y la última diapositiva registrada.
4. **Validación de estabilidad:** comprueba que el cambio detectado no sea una transición momentánea.
5. **Almacenamiento:** si se confirma una nueva diapositiva, la imagen se guarda automáticamente.

## 🧠 Algoritmo de detección

SlideCapture implementa un mecanismo de comparación basado en muestreo de píxeles.

Para optimizar el procesamiento, no analiza todos los píxeles de la imagen, sino que toma muestras utilizando un intervalo definido.

**Parámetros principales:**

| Parámetro | Valor | Descripción |
|---|---:|---|
| SAMPLE_STEP | 4 | Intervalo de muestreo |
| PIXEL_THRESHOLD | 45 | Diferencia RGB mínima por píxel |
| CHANGE_THRESHOLD | 8.0 % | Cambio visual mínimo para detectar una nueva diapositiva |
| STABILITY_THRESHOLD | 2.0 % | Diferencia máxima para considerar estable una imagen |
| REQUIRED_STABLE_CHECKS | 2 | Comprobaciones necesarias para confirmar estabilidad |

Este mecanismo ayuda a evitar capturas duplicadas y reduce los registros ocasionados por cambios visuales transitorios.

## 📂 Estructura del proyecto

```text
SlideCapture/
│
└── src/
    └── slidecapture/
        ├── CaptureWindow.java
        ├── Main.java
        ├── SelectionWindow.java
        ├── ScreenSelector.java
        ├── SlideDetector.java
        └── ImageStorage.java
│
└── captures/
    ├── diapositiva_001.png
    ├── diapositiva_002.png
    └── diapositiva_003.png
```
## 🚀 Ejecución

1. Clona el repositorio:

   ```bash
   git clone URL_DEL_REPOSITORIO
   ```
2. Abre el proyecto en IntelliJ IDEA.
3. Configura el JDK 17.
4. Ejecuta la clase `CaptureWindow.java`.
5. Selecciona el área de la pantalla que deseas capturar.
6. Inicia la captura automática de diapositivas.

## 👩‍💻 Desarrollado por

**Marisol Cruz Ulloa** 🎀
