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

## Ejercicio 2: Promedio Académico

En la rama `feature/ejercicio-2-promedio-academico` se implementa el
Ejercicio N. 2 de la guía: una aplicación para calcular el promedio ponderado
de evaluaciones académicas.

Además del enunciado base, se incluye el reto de agregar una cuarta nota. Cada
nota tiene una ponderación editable, y la aplicación valida que todas las
ponderaciones sumen 100%.

### Funcionalidades

- Ingreso de cuatro notas mediante `EditText`.
- Ingreso de cuatro ponderaciones mediante `EditText`.
- Cálculo del promedio ponderado.
- Determinación del estado académico:
  - `Aprobado` cuando el promedio es mayor o igual a 11.
  - `En proceso` cuando el promedio es menor a 11.
- Presentación del promedio con dos decimales.
- Resultado mostrado en dos líneas.
- Botón para limpiar campos y resultado.
- Cierre automático del teclado al usar los botones.
- Validación de campos vacíos con `setError()` y `Toast`.
- Validación de valores no numéricos pegados manualmente.
- Validación de notas entre 0 y 20.
- Validación de ponderaciones entre 0 y 100.
- Validación de suma de ponderaciones igual a 100 con tolerancia decimal.
- Soporte para coma decimal, por ejemplo `15,5`.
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

| Entradas | Resultado esperado |
| --- | --- |
| `14(30%), 16(30%), 18(30%), 15(10%)` | Promedio `16.00` · Aprobado |
| `10(30%), 11(30%), 12(30%), 11(10%)` | Promedio `11.10` · Aprobado |
| `8(40%), 10(30%), 9(20%), 10(10%)` | Promedio `9.00` · En proceso |
| Ponderaciones `50%, 20%, 20%, 5%` | Error: deben sumar 100% |

## Nota

Cada ejercicio de la guía se trabajará en una rama independiente para mantener
separados los cambios de cada práctica.
