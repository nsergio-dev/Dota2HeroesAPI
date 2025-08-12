# Dota2 Heroes API

API REST en **Kotlin + Ktor + Exposed + Koin** que expone héroes de Dota 2 con filtros y catálogo de roles.  
Incluye **Swagger UI**, seed inicial y configuración lista para correr con **Docker** o en local.

## 🚀 Stack
- **Ktor** (server)
- **Koin** (DI)
- **Exposed** (ORM/DSL SQL)
- **PostgreSQL** (DB)
- **HikariCP** (pool)
- **Jackson** (JSON)
- **Swagger UI** (OpenAPI)

---

## 📦 Requisitos
- **Java 17**
- **Docker** y **Docker Compose**
- **Gradle Wrapper** (incluido en el repo)

---

## ⚙️ Variables de entorno

La API lee variables desde el entorno y/o `application.yaml`. Por defecto:

| Variable        | Ejemplo                                    |
|-----------------|--------------------------------------------|
| `DB_URL`        | `jdbc:postgresql://localhost:5432/dota2`   |
| `DB_USER`       | `dota2`                                    |
| `DB_PASSWORD`   | `dota2`                                    |
| `JWT_SECRET`    | `pon_un_secreto_seguro`                    |
| `APP_PORT`      | `8080`                                     |

---

## 🐘 Levantar **solo la base** con Docker (dev rápido)

1. Crea el archivo `.env` en la raíz:
   ```
   POSTGRES_DB=dota2
   POSTGRES_USER=dota2
   POSTGRES_PASSWORD=dota2
   DB_URL_LOCAL=jdbc:postgresql://localhost:5432/dota2
   JWT_SECRET=pon_un_secreto_seguro
   APP_PORT=8080
   ```

2. Sube Postgres:
   ```bash
   docker compose -f docker-compose.yml --env-file .env up -d
   docker compose -f docker-compose.yml ps
   ```

3. Exporta variables en tu terminal:
   ```bash
   export DB_URL=jdbc:postgresql://localhost:5432/dota2
   export DB_USER=dota2
   export DB_PASSWORD=dota2
   export JWT_SECRET=pon_un_secreto_seguro
   ```

4. Ejecuta la API local:
   ```bash
   ./gradlew clean run
   ```

---

## 🧱 Levantar **API + DB** con Docker Compose

> Opción “presentable” (todo dentro de Docker).

1. Asegúrate de tener `.env` con:
   ```
   POSTGRES_DB=dota2
   POSTGRES_USER=dota2
   POSTGRES_PASSWORD=dota2
   JWT_SECRET=pon_un_secreto_seguro
   APP_PORT=8080
   ```

2. Construye y levanta:
   ```bash
   docker compose --env-file .env up -d --build
   docker compose ps
   docker logs -f dota2_api    # para ver logs de la API
   ```

3. Endpoints disponibles:
    - Swagger UI → `http://localhost:8080/swagger`
    - Salud → `GET http://localhost:8080/`

---

## 🗃️ Seed inicial

Al iniciar, la app crea la tabla `heroes` (si no existe) y ejecuta un **seed** con héroes base (Axe, Juggernaut, Crystal Maiden, etc.).  
Puedes ajustar el seed en `app/startup/StartupTasks.kt`.

---

## 🔌 Endpoints

Base URL: `http://localhost:8080/api`

### 1) Listar héroes
`GET /heroes`

**Query params (opcionales):**
- `role` → ej: `Carry`, `Support`, `Nuker`…
- `attr` → `str`, `agi`, `int`, `uni`
- `search` → texto (busca por `name`/`localizedName`)
- `limit` → por defecto 30; si usas `limit=0`, devuelve **todos**
- `offset` → por defecto 0

**Ejemplos:**
```bash
# primeros 10
curl -s "http://localhost:8080/api/heroes?limit=10&offset=0" | jq

# por atributo
curl -s "http://localhost:8080/api/heroes?attr=agi&limit=5" | jq

# por rol + búsqueda
curl -s "http://localhost:8080/api/heroes?role=Carry&search=jug" | jq

# sin límite
curl -s "http://localhost:8080/api/heroes?limit=0" | jq
```

**Respuesta (envoltorio estándar):**
```json
{
  "response": {
    "items": [ /* heroes */ ],
    "limit": 10,
    "offset": 0,
    "total": 125
  },
  "error": null,
  "status": 200,
  "name": "Dota2HeroesAPI"
}
```

---

### 2) Héroe por **ID**
`GET /heroes/{id}`

```bash
curl -s "http://localhost:8080/api/heroes/<UUID>" | jq
```

---

### 3) Héroe por **nombre** (case‑insensitive)
`GET /heroes/name/{name}`

```bash
curl -s "http://localhost:8080/api/heroes/name/axe" | jq
curl -s "http://localhost:8080/api/heroes/name/Crystal%20Maiden" | jq
```

---

### 4) Catálogo de roles
`GET /heroes/meta/roles`

```bash
curl -s "http://localhost:8080/api/heroes/meta/roles" | jq
```

**Respuesta:**
```json
{
  "response": { "roles": ["Carry","Support","Nuker","Durable","Disabler","Initiator","Escape","Pusher","Jungler"] },
  "error": null,
  "status": 200,
  "name": "Dota2HeroesAPI"
}
```

---

## 📚 Swagger / OpenAPI

- UI: `http://localhost:8080/swagger`
- Archivo: `src/main/resources/openapi/documentation.yaml`  
  Si agregas rutas nuevas, recuerda **actualizar** el YAML y **reiniciar** la app para verlas en Swagger.

---

## 🛠️ Troubleshooting

- **`password authentication failed`** → Alinea credenciales entre Docker y tu app (`DB_URL/USER/PASSWORD`).
- **`No transaction in context.`** → Asegúrate de envolver consultas Exposed en `transaction { ... }`.
- **No veo el nuevo endpoint en Swagger** → Reinicia la app y fuerza recarga del navegador (Cmd/Ctrl+Shift+R).
- **`getKoin`/`inject` no aparece** → Agrega `io.insert-koin:koin-ktor` en el módulo del servidor.

---

## 🧱 Arquitectura (resumen)

- `heroes/domain` → entidades e interfaces (sin dependencias de framework)
- `heroes/app` → casos de uso
- `heroes/infra` → Exposed (tablas, mappers, repos)
- `heroes/api` → Ktor (rutas, DTOs HTTP)
- `app/` → arranque, DI, HTTP, seed

---

## 📄 Licencia
MIT — libre para usar, modificar y compartir.
