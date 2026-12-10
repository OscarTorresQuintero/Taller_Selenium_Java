# Taller complementario - Evidencias con Selenium

Aprendiz: Óscar Torres Quintero | Ficha: 3293689

Proyecto Java para los cuatro ejercicios del taller adicional. Requiere JDK 17 o superior, Maven, Chrome y conexión a internet. Usa Selenium 4.27.0; Selenium Manager gestiona el controlador de Chrome cuando está disponible la conexión.

## Ejecución

Abrir la carpeta que contiene `pom.xml` como proyecto Maven en IntelliJ IDEA o VS Code. Ejecutar el método `main` de cada clase. También se puede usar una terminal con Maven instalado, ubicada en esta carpeta:

```powershell
mvn compile
mvn exec:java "-Dexec.mainClass=taller.Ejercicio1"
mvn exec:java "-Dexec.mainClass=taller.Ejercicio2"
mvn exec:java "-Dexec.mainClass=taller.Ejercicio3"
mvn exec:java "-Dexec.mainClass=taller.Ejercicio4"
```

## Archivos generados

| Clase | Evidencias |
| --- | --- |
| Ejercicio1 | `evidencias_consulta/`: 01_catalogo.png, 02_detalle.png, 03_carrito.png |
| Ejercicio2 | `capturas_componentes/`: tarjeta_producto.png, campo_busqueda.png |
| Ejercicio3 | `evidencias_fecha/`: inicio_FECHA_HORA.png, detalle_FECHA_HORA.png |
| Ejercicio4 | `registros/prueba_busqueda.log` (modo anexar) |

Las evidencias se generan al ejecutar el programa y deben revisarse antes de subir el proyecto a GitHub. No se incluyen evidencias simuladas. Capturar el código abierto en el editor y la consola real de cada ejercicio para el documento Word. Los ejercicios 1 y 2 reemplazan los PNG con nombres fijos; el ejercicio 3 no sobrescribe los existentes.
