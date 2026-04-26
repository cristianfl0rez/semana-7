# Ventas diarias - Spring Boot + MySQL + phpMyAdmin

Proyecto basico en Java 21 con arquitectura MVC (`model`, `repository`, `service`, `controller`) y una sola vista web para:

- Crear productos
- Registrar ventas
- Consultar informe diario de productos vendidos

## Requisitos

- Docker y Docker Compose

## Levantar el proyecto

```bash
docker compose up --build
```

Servicios:

- App: http://localhost:8080
- phpMyAdmin: http://localhost:8081
- MySQL: localhost:3306

## Crear la base de datos y tablas desde phpMyAdmin

1. Abre phpMyAdmin en `http://localhost:8081`
2. Ingresa con:
   - Usuario: `root`
   - Password: `root`
3. Ejecuta el script de `schema.sql`

El backend esta configurado con `spring.jpa.hibernate.ddl-auto=validate`, por lo que **solo inicia si la base y tablas existen y coinciden**.

## Endpoints

- `GET /api/productos`
- `POST /api/productos`
- `POST /api/ventas`
- `GET /api/reportes/productos-vendidos?fecha=YYYY-MM-DD`
