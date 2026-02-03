# Proyecto Spring Data 2026

API REST sencilla en capas para estudiantes y asignaturas con Spring Boot, JPA y MySQL.

## Requisitos
- JDK 17
- MySQL 8+

## Configuracion
Ajusta credenciales en `src/main/resources/application.yml`.

## Endpoints
### Asignaturas
- POST `/api/asignaturas`
- GET `/api/asignaturas`
- GET `/api/asignaturas/{id}`
- PUT `/api/asignaturas/{id}`
- GET `/api/asignaturas/{asignaturaId}/estudiantes`

### Estudiantes
- POST `/api/estudiantes`
- GET `/api/estudiantes`
- GET `/api/estudiantes/{id}`
- PUT `/api/estudiantes/{id}`
- PATCH `/api/estudiantes/{id}/asignatura`

## Postman
Coleccion: `postman/estudiantes-asignaturas.postman_collection.json`

## Verificar JDK
```bash
java -version
```

## Ejecutar
```bash
./mvnw spring-boot:run
```
