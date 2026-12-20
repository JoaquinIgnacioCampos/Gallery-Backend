# Atelier Attack — Backend

[Read in English](README.md)

API REST de una galería online de obras originales: catálogo, carrito y compra (con una factura por artista),
encargos a medida con precio acordado, panel del artista y administración.
TPO de Aplicaciones Interactivas (UADE), grupo 11. El frontend está en
[Gallery-Frontend](https://github.com/Pili-v/Gallery-Frontend).

**Stack:** Java 17, Spring Boot (Web, Security con JWT, Data JPA), PostgreSQL, Cloudinary para las fotos y Swagger UI.

## Cómo correrlo

Necesita Java 17 o superior, Docker y una cuenta de Cloudinary (solo para subir fotos).

1. Levantar la base de datos: `docker compose up -d`
2. Copiar `src/main/resources/application.properties.example` a `application.properties` (no se versiona) y completar
   la clave del JWT y `cloudinary.url`. Los datos de la base ya coinciden con `docker-compose.yml`.
3. Levantar la API en `http://localhost:8080`:

```bash
./mvnw spring-boot:run      # en Windows: .\mvnw.cmd spring-boot:run
```

Las tablas se crean solas al arrancar. La documentación interactiva está en
[`/swagger-ui.html`](http://localhost:8080/swagger-ui.html).

## Cómo está organizado

`controllers` (HTTP y validación de entrada) → `services` (reglas de negocio) → `repositories` (JPA). Además: `entities`,
`exceptions` (con un manejador global que responde 400, 403, 404 y 409 con un mensaje claro), `security` (JWT y control
de quién es dueño de cada recurso) y `config`.

## Reglas principales

- **Roles:** `CLIENTE`, `ARTISTA`, `ARTISTA_CLIENTE` y `ADMIN`. La identidad sale siempre del token, no del cuerpo del pedido.
- **Compra:** el checkout es una transacción que bloquea el carrito, valida disponibilidad y stock de todo antes de
  tocar nada, congela los precios en la factura y descuenta el stock.
- **Precios:** un descuento rige solo con fecha de fin vigente. El carrito y la compra calculan el mismo precio.
- **Encargos:** el artista propone el precio, el cliente lo acepta (viendo el monto) y recién al pagar se emite la factura.
- **Obras:** se dan de baja de forma lógica. Cada obra viaja con sus variantes e imágenes; la galería se guarda completa o no se guarda.
- **Listas:** paginadas (máximo 100 por página); una lista vacía responde 204.

## Crear un perfil de artista

`POST /api/usuarios/me/perfil-artista` con `Authorization: Bearer <token>` y el cuerpo
`{ "nombre_artistico": "…", "acepta_encargos": true }`. El cliente pasa a `ARTISTA_CLIENTE`.

## Decisiones de diseño

Las decisiones que dan forma al código están resumidas (en inglés) en [`docs/adr`](docs/adr).
