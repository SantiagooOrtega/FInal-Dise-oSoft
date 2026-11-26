# Alquiler de Bicicletas — API REST

Sistema de alquiler de bicicletas turísticas desarrollado con **Spring Boot 3.2**, **Java 17** y **MongoDB**. Incluye una API REST documentada con Swagger y un panel web escrito 100 % en Java con **Vaadin**.

**Autor:** Santiago Ortega Bolaños

## Tecnologías

| Capa | Tecnología |
|------|------------|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.2.0 (Web, Validation, Data MongoDB) |
| Base de datos | MongoDB 7 (contenedor Docker) |
| Interfaz web | Vaadin Flow 24.3 |
| Documentación API | springdoc-openapi (Swagger UI) |
| Pruebas | JUnit 5 + Spring Boot Test |
| Build | Maven |

## Arquitectura

El proyecto está organizado por capas dentro del paquete `com.turismo.alquiler`:

- **presentacion** (`controller`): `BicicletaController`, `AlquilerController`, `PanelAlquilerView` (Vaadin) y `GlobalExceptionHandler`.
- **negocio** (`service`): `BicicletaService`, `AlquilerService` y el subpaquete `calculo` con la interfaz `CalculadoraCosto` y su implementación `CalculadoraEstandar` (patrón Strategy).
- **datos** (`repository`): `BicicletaRepository` y `AlquilerRepository`, que extienden `MongoRepository`.
- **modelo** (`entity`, `model`, `enums`): documentos `Bicicleta` y `Alquiler`; jerarquía `VehiculoAlquilable` → `BicicletaAlquilable` (herencia y polimorfismo).
- **dto**, **exception** y **config** (`AppConfig`, `DataSeeder`).

## Reglas de negocio

- **Costo base:** horas reales redondeadas al alza × tarifa por hora del tipo de bicicleta.
  - URBANA: $3.500
  - MONTAÑA: $5.000
  - ELÉCTRICA: $7.500
- **Multa:** horas de retraso redondeadas al alza × 50 % de la tarifa.
- **Ejemplo:** URBANA con 4 h de uso y 2 h de retraso → 14.000 + 3.500 = **$17.500**.

## Diagramas de arquitectura

Los diagramas se hicieron en Visual Paradigm. El proyecto editable está en [`docs/diagramas/Alquiler-de-Bicicletas.vpp`](docs/diagramas/Alquiler-de-Bicicletas.vpp).

### 1. Vista de contexto (DFD nivel 0)
![Vista de contexto](docs/diagramas/1-vista-contexto.png)

### 2. Vista funcional (componentes)
![Vista funcional](docs/diagramas/2-vista-funcional.png)

### 3. Vista lógica (clases)
![Vista lógica](docs/diagramas/3-vista-logica.png)

### 4. Vista de desarrollo (paquetes por capas)
![Vista de desarrollo](docs/diagramas/4-vista-desarrollo.png)

### 5. Vista de despliegue
![Vista de despliegue](docs/diagramas/5-vista-despliegue.png)

## Cómo ejecutar

1. Levantar MongoDB con Docker:

   ```bash
   docker run -d --name alquiler-mongo -p 27017:27017 -v alquiler_mongo_data:/data/db mongo:7
   ```

   Si el contenedor ya existe:

   ```bash
   docker start alquiler-mongo
   ```

2. Arrancar la aplicación:

   ```bash
   mvn spring-boot:run
   ```

3. Abrir en el navegador:
   - Panel web: http://localhost:8080/
   - Swagger UI: http://localhost:8080/swagger-ui.html

Al iniciar, `DataSeeder` registra bicicletas de ejemplo si todavía no existen.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| POST | `/api/bicicletas` | Registrar una bicicleta |
| GET | `/api/bicicletas` | Listar todas las bicicletas |
| GET | `/api/bicicletas/{codigo}` | Consultar una bicicleta por código |
| GET | `/api/bicicletas/disponibles?tipo=` | Listar bicicletas disponibles (filtro opcional por tipo) |
| POST | `/api/alquileres/iniciar` | Iniciar un alquiler |
| POST | `/api/alquileres/{id}/finalizar` | Finalizar un alquiler (calcula costo y multa) |
| GET | `/api/alquileres/{id}` | Consultar un alquiler |
| GET | `/api/alquileres/bicicleta/{codigo}` | Historial de alquileres de una bicicleta |

## Pruebas

```bash
mvn test
```
