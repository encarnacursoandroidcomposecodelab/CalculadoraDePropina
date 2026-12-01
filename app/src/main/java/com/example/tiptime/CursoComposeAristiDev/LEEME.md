# UT3 · Diseño de pantallas con Jetpack Compose — ejercicios en Kotlin

Soluciones (.kt) de los PDFs de los módulos 1 a 7.4. La carpeta `app/src/main` tiene la
misma estructura que el proyecto del curso (`com.example.CursoComposeAristiDev`):

```
app/src/main/
├── java/com/example/CursoComposeAristiDev/
│   ├── MainActivity.kt
│   ├── ejercicios/
│   │   ├── modulo1/   Text, Button, Image, Icon y Spacer
│   │   ├── modulo2/   Column, Row, Box, Alignment y Arrangement
│   │   ├── modulo3/   Modifier (ProfileScreen) y weight
│   │   └── modulo4/   TextField, LazyColumn, estado y State Hoisting
│   ├── features/
│   │   ├── MenuScreen.kt
│   │   └── IMC/
│   │       ├── IMCScreen.kt
│   │       ├── IMCResultScreen.kt
│   │       └── composables/  GenderSelector.kt, HeightSelector.kt, CounterSelector.kt
│   ├── core/          AppNavigation.kt, Routes.kt
│   └── ui/theme/      Color.kt (+ Theme.kt y Type.kt, los que crea Android Studio)
└── res/drawable/ic_back.xml
```

## Cómo usarlo

1. Copia el contenido de `app/src/main` dentro de `app/src/main` de tu proyecto de Android Studio.
   `Theme.kt` y `Type.kt` son los que genera Android Studio; si ya los tienes, no hace falta copiarlos.
2. Copia la imagen **gomu** en `app/src/main/res/drawable` (la usan `ImageEjemplo3.kt` y
   `ProfileScreenExample_8.kt`). Se descarga del enlace del PDF del módulo 1:
   https://github.com/ArisGuimera/Android-Expert/tree/main/CursoBasicoAndroid/app/src/main/res/drawable
3. Configura Navigation 3 y la serialización (módulo 6, ver más abajo) y pulsa **Sync Now**.
4. Si tu paquete o tu tema se llaman de otra forma (por ejemplo `CursoComposeAristiDevTheme`),
   cambia la línea `package` de los archivos o el nombre del tema en `MainActivity.kt`.

`MainActivity` arranca la app final (`AppNavigation()`). Para ejecutar en el AVD cualquier otro
ejercicio, comenta `AppNavigation()` y descomenta la línea de ese ejercicio (ya están todas escritas).
Todos los ejercicios tienen además su `@Preview` para verlos en la vista previa.

## Índice de ejercicios

### Módulo 1. Componentes básicos (`ejercicios/modulo1`)
| Apartado | Archivo | Composables |
|---|---|---|
| 1.2 Text | `TextEjemplo1.kt` | `ExampleText`, `TextParametrosExample` (text, modifier, color, fontSize, fontWeight, textAlign) |
| 2.2 Button | `ButtonEjemplo2.kt` | `ButtonSintaxisExample` (2.1), `ButtonExample_2` |
| 3.2 Image | `ImageEjemplo3.kt` | `ImageExample` |
| 4. Investiga: Icon y Spacer | `IconSpacerEjemplo4.kt` | `IconExample`, `SpacerExample` |

### Módulo 2. Organización (`ejercicios/modulo2`)
| Apartado | Archivo | Composables |
|---|---|---|
| 1.2 Column | `ColumnEjemplo4.kt` | `ColumnExample_4` |
| 2.2 Row | `RowEjemplo5.kt` | `RowExample_5` |
| 3.1 Row + Column | `RowColumEjemplo6.kt` | `RowColumnExample_6` |
| 4.1 Box | `BoxEjemplo7_1.kt` | `BoxExample7_1` |
| 4.2 Box con tamaño y alineación | `BoxEjemplo7_2.kt` | `BoxExample7_2`, `BoxNuevePosiciones` (las 9 posiciones) |
| 4.3 Box centrado | `BoxEjemplo7_3.kt` | `BoxExample7_3` |
| 4.4 Column alineada | `ColumnAlinearEjemplo7_4.kt` | `ColumnAlinearExample7_4` (con los 4 Text añadidos) |
| 4.5 Row alineada | `RowAlinearEjemplo7_5.kt` | `RowAlinearExample_7_5` |

### Módulo 3. Modifier (`ejercicios/modulo3`)
| Apartado | Archivo | Composables |
|---|---|---|
| 2. Pantalla de perfil, pasos A–J | `ProfileScreenExample_8.kt` | `ProfileScreen_8` (final) y un composable por paso: `profileScreen_a` … `profileScreen_j` |
| Ejemplo básico de weight | `Ejemplo9.kt` | `Ejemplo9_Paso1` … `Ejemplo9_Paso5`, `Ejemplo9` (paso 6: 3 Box), `Ejemplo9_Row` |

### Módulo 4. TextField y entrada de datos (`ejercicios/modulo4`)
| Apartado | Archivo | Composables |
|---|---|---|
| 1.1–1.5 TextField | `TextFieldExample_1.kt` | `TextFieldExample_1_Paso1` … `_Paso4`, `TextFieldExample_1` (final con label) |
| 2.2 LazyColumn | `ListExample_2.kt` | `ListExample_2_NoOptimizada`, `ListExample_2_LazyColumn`, `ListExample_2` (con cabecera) |
| 3.1–3.2 Estado | `StateExample_3.kt` | `CounterScreenSinEstado`, `CounterScreen` (remember) |
| 3.3 rememberSaveable | `CounterExample_3.kt` | `CounterScreenSaveable` |
| 4.1–4.5 State Hoisting | `StateHoistingExample_4.kt` | `CounterScreen_Example4`, `CounterReusable`, y los de la teoría: `ContadorSinStateHoisting`, `Pantalla`, `Contador` |
| 4.6 TextField + State Hoisting | `Ejercicio2_TextField_StateHoisting.kt` | `Ejercicio2_TextField_StateHoisting` (padre), `CampoDeTexto` (hijo sin estado), `MiPantalla` |

### Módulos 5 a 7.4. IMC App (`features`, `core`, `ui/theme`)
La app se va construyendo módulo a módulo; los archivos contienen la versión final (7.4) y los
comentarios indican de qué módulo es cada parte.

| Módulo | Qué se hace | Archivos |
|---|---|---|
| 5 | Menú principal con Scaffold, TopAppBar y dos botones separados con Spacer | `features/MenuScreen.kt` |
| 6 | Navigation 3: rutas `Menu` e `IMC`, `NavDisplay` y navegación al pulsar el botón | `core/Routes.kt`, `core/AppNavigation.kt`, `features/IMC/IMCScreen.kt` |
| 7 | `GenderSelector` y `GenderCard` (Card con colors) | `features/IMC/composables/GenderSelector.kt` |
| 7.2 | `HeightSelector` con Slider (120–220 cm); colores guardados en Color.kt | `HeightSelector.kt`, `ui/theme/Color.kt` |
| 7.3 | `CounterSelector`/`CounterCard`, botón Calcular, `calculateBMI`, `IMCResultScreen` y ruta `IMCResult` | `CounterSelector.kt`, `IMCScreen.kt`, `IMCResultScreen.kt`, `Routes.kt`, `AppNavigation.kt` |
| 7.4 | Colores del tema, icono atrás en el topBar, Cards redondeadas, FloatingActionButton, botones Calcular/Recalcular y resultado con 2 decimales | los anteriores + `res/drawable/ic_back.xml` |

## Configuración de Gradle para Navigation 3 (módulo 6)

`gradle/libs.versions.toml` (añadir a lo que ya tienes):

```toml
[versions]
navigation3 = "1.1.5"
kotlinxSerialization = "1.9.0"

[libraries]
androidx-navigation3-runtime = { module = "androidx.navigation3:navigation3-runtime", version.ref = "navigation3" }
androidx-navigation3-ui = { module = "androidx.navigation3:navigation3-ui", version.ref = "navigation3" }
kotlinx-serialization-core = { module = "org.jetbrains.kotlinx:kotlinx-serialization-core", version.ref = "kotlinxSerialization" }

[plugins]
kotlin-serialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
```

`app/build.gradle.kts` (añadir a lo que ya tienes):

```kotlin
plugins {
    // Plugin de Kotlin para la serialización
    alias(libs.plugins.kotlin.serialization)
}

dependencies {
    // Las 3 librerías o dependencias
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.kotlinx.serialization.core)
}
```

## Cambios respecto al código de las diapositivas

Se ha seguido el código de los PDFs; solo se han corregido estos fallos:

- **Fórmula del IMC**: faltaban paréntesis → `weight / (heightMetres * heightMetres)` (lo avisa el propio PDF 7.3).
- **libs.versions.toml**: `kotlinx-serialization-code` → `kotlinx-serialization-core` y se añade su `version.ref` (lo avisa el PDF 6).
- **AppNavigation (7.3, punto 7.2)**: `IMCResultScreen { data.result }` pasaba la lambda como `onBackSelected`
  y siempre mostraba 20.0 → `IMCResultScreen(result = data.result, onBackSelected = …)`.
- **CounterSelector**: los callbacks son `() -> Unit` y no `() -> Int` (lo avisa el PDF 7.3).
- **BoxEjemplo7_3**: `Alignment.center` → `Alignment.Center`.
- **RowEjemplo5**: la función se llamaba `RowExample_4`; ahora es `RowExample_5`.
- **TextEjemplo1**: `crearText` ignoraba su parámetro y siempre escribía "Pepe".
- **ImageEjemplo3**: a `ImageExample` le faltaba `@Composable`.
- **Slider**: `colorControlColor` no existía en Color.kt → `colorControl`. `copy(alpha = 025f)` se
  comporta como blanco opaco (25f no es 0.25f), así que se usa directamente `Color.White`, que es lo que se ve en el PDF.
- **Color.kt**: se mantiene `colorUnSelectedCard` porque `HeightSelector` y `CounterCard` lo siguen usando en la versión final.
- **IMCScreen**: usa `rememberSaveable` en lugar de `remember` para no perder los datos al rotar el móvil
  ni al volver desde `IMCResultScreen` con Recalcular.
- **Ejercicio2_TextField_StateHoisting**: el estado está de verdad en el padre y el `TextField` está en un
  hijo sin estado (`CampoDeTexto`), que es lo que pide el apartado.
- **Nombres**: `GenderSeletor.kt` → `GenderSelector.kt`, `ConterCardPreview` → `CounterCardPreview`,
  `…StateHosting` → `…StateHoisting`.
