# Skinlytic

Aplicacion Android de gestion de rutinas de cuidado facial (rutina diurna y rutina nocturna), control de caducidad según código PAO y consulta de ingredientes, desarrollada en Kotlin con Jetpack Compose, arquitectura MVVM y persistencia local con Room para la Actividad de la UT2 del módulo de Programación Multimedia y Dispositivos Móviles (2º DAM).

## Alcance del MVP (UT2) y funcionalidades pospuestas (UT3)

En esta entrega correspondiente a la UT2 se ha implementado el Producto Minimo Viable (MVP) funcional centrado en la navegacion estructurada, la interfaz declarativa en Jetpack Compose, la arquitectura MVVM con `ViewModelProvider.Factory` y la persistencia local en Room.

### Implementado en este MVP (UT2)
- **Pantalla de inicio (`HomeScreen`)**: Presenta saludo, fecha, bloque informativo del clima/consejo y acceso directo a la Rutina diurna y a la Rutina nocturna con tarjetas estilizadas y textos externalizados en `strings.xml`.
- **Catalogo por rutina (`RoutineCatalogScreen`)**: Vista parametrizada segun la rutina (`day` / `night`) que adapta la cabecera y los colores, muestra los cosmeticos en un listado dinamico (`LazyColumn`) con tarjetas (`CosmeticCard`) y permite alternar entre productos vigentes y caducados (`ExpirationFilterToggle`).
- **Navegacion y menu lateral**: Rutas tipadas mediante `AppRoute` (`sealed class`), `AppNavHost` centralizado, `ModalNavigationDrawer` y `FloatingActionButton` con opciones para anadir cosmetico, cambiar de rutina o volver al inicio.
- **Alta, edicion y eliminacion (`CosmeticEditorScreen`)**: Formulario para crear o modificar registros en Room, con conversion entre milisegundos (`Long`) y formato legible `dd.MMM.yyyy`, seleccion de rutina de uso, guardado mediante `CosmeticViewModel` y borrado de registros existentes.
- **Persistencia local y datos de prueba**: Entidad `CosmeticEntity`, `CosmeticDao`, `AppDatabase` (Singleton), `CosmeticRepository`, `CosmeticViewModel`, `CosmeticViewModelFactory` y carga inicial de datos de ejemplo mediante `CosmeticMockData`.

### Adaptaciones y funcionalidades pospuestas para la UT3
- **Camara y selector de galeria**: En el diseno de la UT1 se contempla asignar fotografias desde la camara o la galeria con comprobacion de caracteristicas mediante `PackageManager.hasSystemFeature()` y gestion de permisos. En este MVP de la UT2 se utiliza una imagen por defecto (`default_image`) y se pospone la integracion de camara, galeria y selector de caducidad avanzado para la UT3.
- **Datos meteorologicos en tiempo real y conectividad**: En este MVP los textos de saludo, fecha y clima se gestionan mediante recursos localizados en `strings.xml`; el consumo de API REST meteorologica y la gestion de red con `ConnectivityManager` quedan previstos para fases posteriores.
- **Analisis avanzado de ingredientes**: Se almacena la composicion (`composition`) de cada cosmetico y se deja para futuras iteraciones el resaltado automatico de activos o posibles irritantes.

## Arquitectura y organizacion del proyecto

El proyecto sigue el patron MVVM separando la capa de datos, la capa de logica/estado y la capa de interfaz de usuario:

| Capa / Carpeta | Archivos principales | Responsabilidad |
| :--- | :--- | :--- |
| Entrada y aplicacion | `SkinlyticApplication.kt`, `MainActivity.kt` | Inicializacion de dependencias y enlace con `AppNavHost` |
| `data/local` | `AppDatabase.kt`, `CosmeticDao.kt`, `CosmeticEntity.kt`, `CosmeticMockData.kt` | Base de datos Room (Singleton), consultas `Flow`/CRUD, entidad y datos de prueba |
| `data/repository` | `CosmeticRepository.kt` | Abstraccion del acceso a datos sobre `CosmeticDao` |
| `ui/viewmodel` | `CosmeticViewModel.kt`, `CosmeticViewModelFactory.kt` | Estado con `StateFlow`, calculo PAO, operaciones en `viewModelScope` y `Factory` |
| `ui/navigation` | `AppRoute.kt`, `AppNavHost.kt` | Rutas tipadas (`sealed class`), grafo de navegacion y paso de argumentos |
| `ui/screens` | `HomeScreen.kt`, `RoutineCatalogScreen.kt`, `CosmeticEditorScreen.kt` | Pantallas principales del MVP |
| `ui/components` | `CosmeticCard.kt`, `ExpirationFilterToggle.kt`, `FormatterDate.kt`, `InputField.kt`, `RoutineAccessCard.kt`, `WeatherTipCard.kt` | Componentes visuales reutilizables |
| `ui/theme` y `res` | `Color.kt`, `Theme.kt`, `Type.kt`, `strings.xml`, `drawable/` | Esquemas de color, tipografia, textos externalizados y recursos graficos |

## Compatibilidad y configuracion

- `minSdk`: API 24.
- `targetSdk`: API 34/35.
- `compileSdk`: Configurado para dar soporte a las versiones actuales de las dependencias AndroidX / Compose declaradas en el proyecto.

## Pruebas y comparativa visual (Mockup UT1 vs. App UT2)

La persistencia se ha comprobado creando, editando y eliminando cosmeticos en la base de datos Room, cerrando por completo la aplicacion y volviendola a abrir para verificar que los cambios se mantienen.

A continuacion se recoge la comparativa entre el diseno realizado en Figma (UT1) y la aplicacion ejecutada en distintos perfiles de emulador (AVD):

### AVD 1: Pixel 9 | API 37.2 (6,24")

| Pantalla | Mockup UT1 (Figma) | Captura App UT2 (Emulador 1) |
| :--- | :--- | :--- |
| Inicio (`HomeScreen`) | `![Mockup Inicio](docs/screenshots/mockup_home.png)` | `![Captura Inicio AVD 1](docs/screenshots/avd1_home.png)` |
| Catalogo Rutina diurna | `![Mockup Catalogo Dia](docs/screenshots/mockup_day.png)` | `![Captura Catalogo Dia AVD 1](docs/screenshots/avd1_catalog_day.png)` |
| Catalogo Rutina nocturna | `![Mockup Catalogo Noche](docs/screenshots/mockup_night.png)` | `![Captura Catalogo Noche AVD 1](docs/screenshots/avd1_catalog_night.png)` |
| Editor de cosmetico | `![Mockup Editor](docs/screenshots/mockup_edit_add.png)` | `![Captura Editor AVD 1](docs/screenshots/avd1_editor.png)` |

### AVD 2: Small Phone | API 37.0 (4,65")

| Pantalla | Mockup UT1 (Figma) | Captura App UT2 (Emulador 2) |
| :--- | :--- | :--- |
| Inicio (`HomeScreen`) | `![Mockup Inicio](docs/screenshots/mockup_home.png)` | `![Captura Inicio AVD 2](docs/screenshots/avd2_home.png)` |
| Catalogo Rutina diurna | `![Mockup Catalogo Dia](docs/screenshots/mockup_day.png)` | `![Captura Catalogo Dia AVD 2](docs/screenshots/avd2_catalog_day.png)` |
| Catalogo Rutina nocturna | `![Mockup Catalogo Noche](docs/screenshots/mockup_night.png)` | `![Captura Catalogo Noche AVD 2](docs/screenshots/avd2_catalog_night.png)` |
| Editor de cosmetico | `![Mockup Editor](docs/screenshots/mockup_edit_add.png)` | `![Captura Editor AVD 2](docs/screenshots/avd2_editor.png)` |

## Uso de IA

Durante el desarrollo de esta practica se ha utilizado **Gemini** como herramienta de apoyo tecnico, bajo revision y adaptacion propia del codigo para su defensa oral:

- **Planificacion y estructura MVVM / Jetpack Compose**: Organizacion de paquetes (`data`, `repository`, `viewmodel`, `navigation`, `ui`), rutas en `AppRoute` (`sealed class`), configuracion de `AppNavHost`, `ModalNavigationDrawer` y reutilizacion de pantallas y componentes.
- **Persistencia y datos de prueba**: Definicion de datos de muestra para rutinas diurna y nocturna en `CosmeticMockData`, conversion de fechas (`Long` a `dd.MMM.yyyy`) y apoyo en la resolucion de errores de compilacion relacionados con KSP / Built-in Kotlin y versiones de SDK/dependencias.
- **Ajustes de interfaz y documentacion**: Refinamiento de composables (`HomeScreen`, `RoutineCatalogScreen`, `CosmeticEditorScreen`, `WeatherTipCard`, `RoutineAccessCard`) y redaccion de este documento `README.md`.

Todo el codigo generado o asistido ha sido revisado y probado en ejecucion (incluido `CosmeticViewModelFactory`, el paso de parametros por rutas y las operaciones de `CosmeticDao` / `CosmeticRepository`).