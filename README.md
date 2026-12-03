# rsz-pz13 — MovieStore

Навчальний інтернет-магазин фільмів (практичне заняття 1.3 — самостійний CRUD власної сутності,
лише backend). Продовження проєкту із занять 1.1–1.2: до фільмів додано рецензії (`Review`)
з повним CRUD.

**Стек:** Spring Boot 3.4.13, Java 21, Maven.

## Структура

Пакет `com.ua.moviestore`, багатошарова архітектура з інтерфейсами на межах шарів:

- `domain` — доменні моделі `Movie`, `Review`
- `repository` — `MovieRepository` / `ReviewRepository` + in-memory реалізації
- `service` — `MovieService` / `ReviewService` + реалізації, маппери `MovieMapper` / `ReviewMapper`
- `web` — `MovieController`, `ReviewController`; DTO `...CardDto` / `...DetailDto` (вихідні), `...Request` (вхідні, без `id`)
- `exception` — `MovieNotFoundException`, `ReviewNotFoundException` (404)
- `config` — `MovieSeeder` (5 фільмів), `ReviewSeeder` (5 рецензій)

## Запуск

```bash
./mvnw spring-boot:run
```

### Через Docker Compose

```bash
docker compose up -d --build   # зібрати образ і запустити на http://localhost:8080
docker compose logs -f         # логи
docker compose down            # зупинити
```

Образ збирається у два етапи (`Dockerfile`): JDK 21 + Maven Wrapper збирають jar,
у фінальному образі лишається тільки JRE 21 і `app.jar`.

## Ендпоінти

| Метод | Шлях | Відповідь |
|---|---|---|
| GET | `/api/movies` | перелік карток фільмів (`200`) |
| GET | `/api/movies?genre=Драма` | перелік, відфільтрований за жанром (`200`) |
| GET | `/api/movies?minRating=8` | фільми з рейтингом від 8 (`200`); поєднується з `genre` |
| GET | `/api/movies/{id}` | один фільм з деталями (`200`); неіснуючий id → `404` |
| POST | `/api/movies` | створити фільм з тіла `MovieRequest` → `201 Created` |
| PUT | `/api/movies/{id}` | оновити фільм → `200`; неіснуючий id → `404` |
| DELETE | `/api/movies/{id}` | видалити фільм → `204 No Content`; неіснуючий id → `404` |
| GET | `/api/reviews` | перелік карток рецензій (`200`) |
| GET | `/api/reviews?movieId=1` | рецензії до одного фільму (`200`) |
| GET | `/api/reviews/{id}` | одна рецензія з деталями (`200`); неіснуючий id → `404` |
| POST | `/api/reviews` | створити рецензію з `ReviewRequest` → `201`; неіснуючий фільм → `404` |
| PUT | `/api/reviews/{id}` | оновити рецензію → `200`; неіснуюча рецензія чи фільм → `404` |
| DELETE | `/api/reviews/{id}` | видалити рецензію → `204`; неіснуючий id → `404` |

Приклади `curl` — у [requests.md](requests.md).
