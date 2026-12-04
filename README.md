# Skinlytic

Aplicación Android de gestión de rutinas de cuidado facial (rutina diurna y rutina nocturna), control de caducidad según código PAO y consulta de ingredientes, desarrollada en Kotlin con Jetpack Compose, arquitectura MVVM y persistencia local con Room para la Actividad de la UT2 del módulo de Programación Multimedia y Dispositivos Móviles (2.º DAM).

## Alcance del MVP (UT2) y funcionalidades pospuestas (UT3)

En esta entrega correspondiente a la UT2 se ha implementado el Producto Mínimo Viable (MVP) funcional centrado en la navegación estructurada, la interfaz declarativa en Jetpack Compose, la arquitectura MVVM con `ViewModelProvider.Factory` y la persistencia local en Room.

### Implementado en este MVP (UT2)
- **Pantalla de inicio (`HomeScreen`)**: Presenta saludo, fecha, bloque informativo del clima/consejo y acceso directo a la Rutina diurna y a la Rutina nocturna con tarjetas estilizadas y textos externalizados en `strings.xml`.
- **Catálogo por rutina (`RoutineCatalogScreen`)**: Vista parametrizada según la rutina (`day` / `night`) que adapta la cabecera y los colores, muestra los cosméticos en un listado dinámico (`LazyColumn`) con tarjetas (`CosmeticCard`) y permite alternar entre productos vigentes y caducados (`ExpirationFilterToggle`).
- **Navegación y menú lateral**: Rutas tipadas mediante `AppRoute` (`sealed class`), `AppNavHost` centralizado, `ModalNavigationDrawer` y `FloatingActionButton` con opciones para añadir cosmético, cambiar de rutina o volver al inicio.
- **Alta, edición y eliminación (`CosmeticEditorScreen`)**: Formulario para crear o modificar registros en Room, con conversión entre milisegundos (`Long`) y formato legible `dd.MMM.yyyy`, selección de rutina de uso, guardado mediante `CosmeticViewModel` y borrado de registros existentes.
- **Persistencia local y datos de prueba**: Entidad `CosmeticEntity`, `CosmeticDao`, `AppDatabase` (Singleton), `CosmeticRepository`, `CosmeticViewModel`, `CosmeticViewModelFactory` y carga inicial de datos de ejemplo mediante `CosmeticMockData`.

### Adaptaciones y funcionalidades pospuestas para la UT3
- **Cámara y selector de galería**: En el diseño de la UT1 se contempla asignar fotografías desde la cámara o la galería con comprobación de características mediante `PackageManager.hasSystemFeature()` y gestión de permisos. En este MVP de la UT2 se utiliza una imagen por defecto (`default_image`) y se pospone la integración de cámara, galería y selector de caducidad avanzado para la UT3.
- **Datos meteorológicos en tiempo real y conectividad**: En este MVP los textos de saludo, fecha y clima se gestionan mediante recursos localizados en `strings.xml`; el consumo de API REST meteorológica y la gestión de red con `ConnectivityManager` quedan previstos para fases posteriores.
- **Análisis avanzado de ingredientes**: Se almacena la composición (`composition`) de cada cosmético y se deja para futuras iteraciones el resaltado automático de activos o posibles irritantes.
- **Navegación**: En el diseño original, no se iba a utilizar un menú en el catálogo para navegar por la app, sino solamente los botones para "Volver", dado que ambas rutinas se encuentran accesibles en la pantalla de Inicio.

## Arquitectura y organización del proyecto

El proyecto sigue el patrón MVVM separando la capa de datos, la capa de lógica/estado y la capa de interfaz de usuario:

| Capa / Carpeta | Archivos principales | Responsabilidad |
| :--- | :--- | :--- |
| Entrada y aplicación | `SkinlyticApplication.kt`, `MainActivity.kt` | Inicialización de dependencias y enlace con `AppNavHost` |
| `data/local` | `AppDatabase.kt`, `CosmeticDao.kt`, `CosmeticEntity.kt`, `CosmeticMockData.kt` | Base de datos Room (Singleton), consultas `Flow`/CRUD, entidad y datos de prueba |
| `data/repository` | `CosmeticRepository.kt` | Abstracción del acceso a datos sobre `CosmeticDao` |
| `ui/viewmodel` | `CosmeticViewModel.kt`, `CosmeticViewModelFactory.kt` | Estado con `StateFlow`, cálculo PAO, operaciones en `viewModelScope` y `Factory` |
| `ui/navigation` | `AppRoute.kt`, `AppNavHost.kt` | Rutas tipadas (`sealed class`), grafo de navegación y paso de argumentos |
| `ui/screens` | `HomeScreen.kt`, `RoutineCatalogScreen.kt`, `CosmeticEditorScreen.kt` | Pantallas principales del MVP |
| `ui/components` | `CosmeticCard.kt`, `ExpirationFilterToggle.kt`, `FormatterDate.kt`, `InputField.kt`, `RoutineAccessCard.kt`, `WeatherTipCard.kt` | Componentes visuales reutilizables |
| `ui/theme` y `res` | `Color.kt`, `Theme.kt`, `Type.kt`, `strings.xml`, `drawable/` | Esquemas de color, tipografía, textos externalizados y recursos gráficos |

## Compatibilidad y configuración

- `minSdk`: API 24.
- `targetSdk`: API 34/35.
- `compileSdk`: Configurado para dar soporte a las versiones actuales de las dependencias AndroidX / Compose declaradas en el proyecto.

## Pruebas y comparativa visual (Mockup UT1 vs. App UT2)

La persistencia se ha comprobado creando, editando y eliminando cosméticos en la base de datos Room, cerrando por completo la aplicación y volviéndola a abrir para verificar que los cambios se mantienen.

A continuación se recoge la comparativa entre el diseño realizado en Figma (UT1) y la aplicación ejecutada en distintos perfiles de emulador (AVD):

### AVD 1: Pixel 9 | API 37.2 (6,24")

| Pantalla | Mockup UT1 (Figma) | Captura App UT2 (Emulador 1) |
| :--- | :--- | :--- |
| Inicio (`HomeScreen`) | <img src="docs/screenshots/mockup_home.png" alt="Mockup Inicio" width="220" /> | <img src="docs/screenshots/avd1_home.png" alt="Captura Inicio AVD 1" width="220" /> |
| Catálogo Rutina diurna | <img src="docs/screenshots/mockup_day.png" alt="Mockup Catálogo Día" width="220" /> | <img src="docs/screenshots/avd1_catalog_day.png" alt="Captura Catálogo Día AVD 1" width="220" /> |
| Catálogo Rutina nocturna | <img src="docs/screenshots/mockup_night.png" alt="Mockup Catálogo Noche" width="220" /> | <img src="docs/screenshots/avd1_catalog_night.png" alt="Captura Catálogo Noche AVD 1" width="220" /> |
| Editor de cosmético | <img src="docs/screenshots/mockup_edit_add.png" alt="Mockup Editor" width="220" /> | <img src="docs/screenshots/avd1_editor.png" alt="Captura Editor AVD 1" width="220" /> |

### AVD 2: Small Phone | API 37.0 (4,65")

| Pantalla | Mockup UT1 (Figma) | Captura App UT2 (Emulador 2) |
| :--- | :--- | :--- |
| Inicio (`HomeScreen`) | <img src="docs/screenshots/mockup_home.png" alt="Mockup Inicio" width="220" /> | <img src="docs/screenshots/avd2_home.png" alt="Captura Inicio AVD 2" width="220" /> |
| Catálogo Rutina diurna | <img src="docs/screenshots/mockup_day.png" alt="Mockup Catálogo Día" width="220" /> | <img src="docs/screenshots/avd2_catalog_day.png" alt="Captura Catálogo Día AVD 2" width="220" /> |
| Catálogo Rutina nocturna | <img src="docs/screenshots/mockup_night.png" alt="Mockup Catálogo Noche" width="220" /> | <img src="docs/screenshots/avd2_catalog_night.png" alt="Captura Catálogo Noche AVD 2" width="220" /> |
| Editor de cosmético | <img src="docs/screenshots/mockup_edit_add.png" alt="Mockup Editor" width="220" /> | <img src="docs/screenshots/avd2_editor.png" alt="Captura Editor AVD 2" width="220" /> |

Para el segundo emulador, es necesario hacer scroll para poder visualizar las pantallas completamente.

## Uso de IA

Durante el desarrollo de esta práctica se ha utilizado **Gemini** como herramienta de apoyo técnico, bajo revisión y adaptación propia del código para su defensa oral:

- **Planificación y estructura MVVM / Jetpack Compose**: Organización de paquetes (`data`, `repository`, `viewmodel`, `navigation`, `ui`), rutas en `AppRoute` (`sealed class`), configuración de `AppNavHost`, `ModalNavigationDrawer` y reutilización de pantallas y componentes.
- **Persistencia y datos de prueba**: Definición de datos de muestra para rutinas diurna y nocturna en `CosmeticMockData`, conversión de fechas (`Long` a `dd.MMM.yyyy`) y apoyo en la resolución de errores de compilación relacionados con KSP / Built-in Kotlin y versiones de SDK/dependencias.
- **Ajustes de interfaz y documentación**: Refinamiento de composables (`HomeScreen`, `RoutineCatalogScreen`, `CosmeticEditorScreen`, `WeatherTipCard`, `RoutineAccessCard`) y redacción de este documento `README.md`.

Todo el código generado o asistido ha sido revisado y probado en ejecución (incluido `CosmeticViewModelFactory`, el paso de parámetros por rutas y las operaciones de `CosmeticDao` / `CosmeticRepository`).