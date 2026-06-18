# Mi Mascota Pokémon

Aplicación móvil desarrollada en **Kotlin con Jetpack Compose**, donde el usuario puede crear, modificar y eliminar sus preferencias de una mascota Pokémon.  
La app utiliza **SharedPreferences** para guardar los datos localmente en el dispositivo.

## Descripción

Esta aplicación permite al usuario seleccionar una mascota Pokémon como compañero, registrar su nombre de entrenador, asignarle un apodo a la mascota y activar o desactivar notificaciones.

El objetivo principal es aplicar el uso de **SharedPreferences** para almacenar preferencias del usuario de manera local, permitiendo realizar las acciones básicas de:

- Crear preferencias
- Modificar preferencias
- Eliminar preferencias

## Funcionalidades

- Registro del nombre del entrenador.
- Registro del apodo de la mascota.
- Selección de una mascota Pokémon.
- Activación o desactivación de notificaciones.
- Guardado de preferencias usando SharedPreferences.
- Modificación de datos guardados.
- Eliminación completa de las preferencias.
- Cambio visual del fondo según el Pokémon seleccionado.
- Visualización de imagen, nombre y tipo del Pokémon.

## Pokémon disponibles

La aplicación incluye las siguientes mascotas:

- Pikachu - Tipo Eléctrico
- Charmander - Tipo Fuego
- Squirtle - Tipo Agua
- Bulbasaur - Tipo Planta

## Tecnologías utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3
- SharedPreferences
- Recursos Drawable para imágenes

## Estructura principal del código

El proyecto contiene una actividad principal llamada `MainActivity`, donde se carga el tema de la aplicación y se ejecuta el componente principal `App()`.

Dentro de `App()` se manejan:

- Las preferencias del usuario con `getSharedPreferences`.
- La lista de Pokémon disponibles mediante una data class llamada `Mascota`.
- Los estados de la interfaz con `remember` y `mutableStateOf`.
- Los campos de texto para el entrenador y el apodo.
- La selección de Pokémon.
- Los botones para crear, modificar y eliminar preferencias.

## Data class utilizada

```kotlin
data class Mascota(
    val nombre: String,
    val tipo: String,
    val imagen: Int,
    val color: Color
)