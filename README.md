# Math Brain 🧠
> Aplicación Android de Entrenamiento Mental Matemático

**Math Brain** es una aplicación nativa para Android diseñada para entrenar el cálculo mental del usuario a través de operaciones matemáticas básicas con tiempo limitado. Está desarrollada en **Kotlin** aplicando la arquitectura **MVVM** (Model-View-ViewModel) y componentes de **Android Jetpack**.

---

## 🚀 Características Principales

* **3 Niveles de Dificultad:** Ajustan el rango de números y los operadores disponibles.
* **Temporizador Visual:** Gestión del tiempo mediante `CountDownTimer` con una barra de progreso que cambia a alerta (rojo) cuando quedan 10 segundos o menos.
* **Opciones Dinámicas:** Generación de 4 opciones de respuesta (1 correcta, 3 distractores) presentadas en una interfaz de `CardViews` clickeables.
* **Sistema de Racha:** Indicador visual (🔥) que se activa al obtener 2 o más respuestas correctas consecutivas.
* **Historial de Partidas:** Registro volátil en memoria (usando `companion object`) que calcula promedios de puntuación por nivel al finalizar cada juego.
* **Configuración Personalizada:** Ajuste del tiempo de juego (30, 60, 90 o 120 segundos) mediante un `SeekBar`.
* **Diseño Moderno:** Interfaz basada en **Material Design 3** (Tema Oscuro), sin uso de bases de datos persistentes.

---

## 🛠️ Tecnologías y Entorno de Desarrollo

* **IDE:** Android Studio
* **Lenguaje:** Kotlin 1.9+
* **Arquitectura:** MVVM (ViewModel + LiveData)
* **UI/UX:** Material Design 3, CardView, RecyclerView, ConstraintLayout.
* **Build System:** Gradle (Kotlin DSL)
* **Compatibilidad:** Probado en Android 13 (API Level 33)

---

## 📊 Niveles de Dificultad

| Nivel | Rango Mínimo | Rango Máximo | Operadores Permitidos |
| :--- | :---: | :---: | :--- |
| **Fácil** | 0 | 10 | `+`, `-` |
| **Intermedio** | 0 | 20 | `+`, `-`, `*` |
| **Avanzado** | 1 | 50 | `+`, `-`, `*`, `/` |

*(Nota: En el nivel Avanzado el rango inicia en 1 para evitar divisiones entre cero).*

---

## 🏗️ Arquitectura del Proyecto (MVVM)

El proyecto está modularizado separando estrictamente la lógica de la interfaz visual:

### Modelos (`Model`)
* **`Dificultad.kt`:** Enum que define rangos y operadores por nivel.
* **`Operacion.kt`:** Data class que almacena la pregunta, respuesta correcta y las 4 opciones mezcladas.
* **`Partida.kt`:** Data class del resultado de una sesión con marca de tiempo auto-generada.
* **`GameSettings.kt`:** Singleton que gestiona la configuración de tiempo.

### Vistas (`View`)
Las Activities **no contienen lógica de negocio**, únicamente observan a `LiveData` para actualizar la interfaz.
* **`MainActivity.kt`:** Menú principal y selección de nivel.
* **`GameActivity.kt`:** Pantalla de juego interactiva.
* **`HistorialActivity.kt`:** Muestra la lista de partidas jugadas y promedios mediante un `RecyclerView` y su `PartidaAdapter.kt`.
* **`SettingsActivity.kt`:** Pantalla de configuración de tiempo.

### ViewModels (`ViewModel`)
* **`JuegoViewModel.kt`:** Gestiona el estado de la partida activa (tiempo, puntuación, racha). El temporizador sobrevive a cambios de configuración de pantalla sin generar fugas de memoria.
* **`HistorialViewModel.kt`:** Almacena la lista de partidas terminadas durante el ciclo de vida de la aplicación.

---

## 📸 Capturas de Pantalla

*(Nota: Sustituye estas rutas por las imágenes reales cuando las subas a tu repositorio en una carpeta `/docs` o `/assets`)*

| Menú Principal | Pantalla de Juego | Alerta de Tiempo | Historial |
| :---: | :---: | :---: | :---: |
| <img src="ruta_a_imagen_main.png" width="200"/> | <img src="ruta_a_imagen_game.png" width="200"/> | <img src="ruta_a_imagen_alerta.png" width="200"/> | <img src="ruta_a_imagen_historial.png" width="200"/> |

---

## 🧑‍💻 Autor

**Jaime Alejandro Serrano Vazquez** *Ingeniería en Sistemas Computacionales* Instituto Tecnológico de Celaya (ITC)  
Materia: Tópicos Avanzados de Programación
