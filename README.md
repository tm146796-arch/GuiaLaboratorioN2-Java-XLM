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

## Ejercicio 3: Cotizador de Consumo Eléctrico

En la rama `feature/ejercicio-3-consumo-electrico` se implementa el Ejercicio
N. 3 de la guía: una aplicación para estimar el consumo eléctrico mensual de un
equipo y calcular su costo aproximado.

Además del enunciado base, se incluye el reto del descuento opcional. Si el
campo de descuento queda vacío, se toma como `0%`.

### Funcionalidades

- Ingreso del nombre del equipo.
- Ingreso de potencia en watts.
- Ingreso de horas de uso por día.
- Ingreso de días de uso al mes.
- Ingreso de tarifa en S/ por kWh.
- Ingreso opcional de descuento.
- Cálculo de consumo mensual en kWh.
- Cálculo de costo antes del descuento.
- Cálculo de costo final con descuento.
- Resultado mostrado en varias líneas.
- Botón para limpiar campos y resultado.
- Cierre automático del teclado al usar los botones.
- Validación de nombre obligatorio con `setError()` y `Toast`.
- Validación de campos obligatorios con `setError()` y `Toast`.
- Validación de valores no numéricos pegados manualmente.
- Validación de potencia mayor que 0.
- Validación de horas mayores que 0 y máximo 24.
- Validación de días entre 1 y 31.
- Validación de tarifa mayor que 0.
- Validación de descuento entre 0 y 100.
- Soporte para coma decimal, por ejemplo `0,75`.
- Traducciones para inglés, español y portugués de Brasil.

### Archivos principales

- `app/src/main/AndroidManifest.xml`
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
| Laptop, `60 W`, `8 h/día`, `22 días`, `S/ 0.75`, `0%` | `10.56 kWh` · `S/ 7.92` |
| Refrigeradora, `150 W`, `12 h/día`, `30 días`, `S/ 0.80`, `0%` | `54.00 kWh` · `S/ 43.20` |
| Laptop, `60 W`, `8 h/día`, `22 días`, `S/ 0.75`, `10%` | Costo final `S/ 7.13` |
| Horas `30` | Error: máximo 24 horas por día |
| Nombre vacío | Mensaje de validación |

## Nota

Cada ejercicio de la guía se trabajará en una rama independiente para mantener
separados los cambios de cada práctica.
