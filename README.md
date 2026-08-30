# GuiaLaboratorioN2-Java-XLM

Proyecto Android desarrollado para la Guía de Laboratorio N. 2 del curso de
Desarrollo de Aplicaciones Móviles.

La práctica trabaja aplicaciones Android usando Java y XML, reforzando entrada
de datos, validación, procesamiento, eventos y presentación de resultados.

## Tecnologías

- Android Studio
- Java
- XML / Views
- Gradle

## Ejercicio 1: Conversor de Temperatura

En la rama `feature/ejercicio-1-conversor-temperatura` se implementa el
Ejercicio N. 1 de la guía: una aplicación para convertir temperaturas entre
Celsius y Fahrenheit.

### Funcionalidades

- Ingreso de una temperatura mediante `EditText`.
- Selección del tipo de conversión mediante `Spinner`.
- Conversión de Celsius a Fahrenheit.
- Conversión de Fahrenheit a Celsius.
- Presentación del resultado con dos decimales.
- Botón para limpiar la temperatura y el resultado.
- Cierre automático del teclado al usar los botones o el selector.
- Interfaz simple con espaciado, panel de formulario y bloque de resultado.
- Validación de campo vacío con `setError()` y `Toast`.
- Validación de valores no numéricos pegados manualmente.
- Soporte para coma decimal, por ejemplo `25,5`.
- Traducciones para inglés, español y portugués de Brasil.

### Archivos principales

- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/java/com/example/cordero/anyi/MainActivity.java`
- `app/src/main/res/values/strings.xml`
- `app/src/main/res/values-es/strings.xml`
- `app/src/main/res/values-pt-rBR/strings.xml`
- `app/src/main/res/values/colors.xml`
- `app/src/main/res/drawable/bg_panel.xml`
- `app/src/main/res/drawable/bg_result.xml`

### Casos de prueba sugeridos

| Entrada | Conversión | Resultado esperado |
| --- | --- | --- |
| `25` | Celsius a Fahrenheit | `77.00 °F` |
| `32` | Fahrenheit a Celsius | `0.00 °C` |
| `-40` | Celsius a Fahrenheit | `-40.00 °F` |
| Campo vacío | Cualquier conversión | Mensaje de validación |

## Nota

Cada ejercicio de la guía se trabajará en una rama independiente para mantener
separados los cambios de cada práctica.
