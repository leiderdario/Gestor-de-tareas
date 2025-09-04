# gestor-tareas

Proyecto Java 17 con Maven para gestión de tareas.

## Estructura
- Paquete base: `com.uc.cartagena.tareas`
- Lógica de dominio y servicio en `src/main/java`
- Pruebas automatizadas en `src/test/java`

## Ejecución

### Compilar y probar
```sh
mvn clean test
```

### Cobertura
El build falla si la cobertura de líneas es menor al 80% (JaCoCo).
Reporte: `target/site/jacoco/index.html`

### CI
Workflow en `.github/workflows/ci.yml` ejecuta pruebas y publica reporte de JaCoCo como artefacto.

## Pruebas
- JUnit 5 y AssertJ
- Pruebas de dominio y servicio

## Opcional
Ejecuta la clase `Main` para probar manualmente (si existe).

## Requisitos
- Java 17
- Maven 3.8+

