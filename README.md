# PetBook

## Descripción

PetBook es una pequeña aplicación de Android desarrollada para demostrar los conceptos básicos de la arquitectura moderna de Android. La aplicación permite a los usuarios ver una lista de mascotas, ver los detalles de cada una y agregar nuevas mascotas a través de un formulario simple.

Toda la información de las mascotas se obtiene de un archivo JSON local que simula una API, y la aplicación incluye un manejo básico de errores y validaciones de formulario.

## Características Principales

*   **100% Kotlin & Jetpack Compose**: La interfaz de usuario está construida de forma nativa y declarativa.
*   **Arquitectura MVVM**: Separación clara de la lógica de negocio (ViewModel) de la UI (Compose) y los datos (Repository).
*   **Fuente de Datos Reactiva**: Utiliza `Flow` de Kotlin para que la UI reaccione automáticamente a los cambios en los datos (por ejemplo, al agregar una nueva mascota).
*   **Navegación con Compose**: Gestión de la navegación entre pantallas usando `NavHost`.
*   **Simulación de API**: Carga los datos desde un archivo `pets.json` local.
*   **Manejo de Errores**: Muestra mensajes de error (usando `Snackbar`) si la fuente de datos no se puede cargar. Incluye un menú desplegable para cambiar entre un archivo JSON válido y uno inexistente, permitiendo probar fácilmente el caso de error.
*   **Diseño Personalizado**: Incluye un diseño visual consistente con fondos degradados y una pantalla de bienvenida personalizada.

## Pasos para Ejecutar

1.  Clona o descarga este repositorio.
2.  Abre el proyecto con una versión reciente de Android Studio (por ejemplo, Iguana o superior).
3.  Espera a que Gradle sincronice todas las dependencias del proyecto.
4.  Selecciona un emulador o conecta un dispositivo físico.
5.  Presiona el botón **Run 'app'** (▶️) en Android Studio.

¡Eso es todo! La aplicación se compilará y se ejecutará en tu dispositivo/emulador.