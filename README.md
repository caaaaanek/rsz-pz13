# rsz-gz12 — MovieStore

Навчальний інтернет-магазин фільмів (самостійна робота до заняття 1.2 — повний CRUD, лише backend).
Продовження проєкту із заняття 1.1.

**Стек:** Spring Boot 3.4.13, Java 21, Maven.

## Структура

Пакет `com.ua.moviestore`, багатошарова архітектура з інтерфейсами на межах шарів:

- `domain` — доменна модель `Movie`
- `repository` — `MovieRepository` + `InMemoryMovieRepository` (сховище в пам'яті)
- `service` — `MovieService` + `MovieServiceImpl`, маппер `MovieMapper`
- `web` — `MovieController`, DTO `MovieCardDto` / `MovieDetailDto` (вихідні), `MovieRequest` (вхідний, без `id`)
- `exception` — `MovieNotFoundException` (404)
- `config` — `MovieSeeder` (початкові 5 фільмів)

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
| GET | `/api/movies/{id}` | один фільм з деталями (`200`); неіснуючий id → `404` |
| POST | `/api/movies` | створити фільм з тіла `MovieRequest` → `201 Created` |
| PUT | `/api/movies/{id}` | оновити фільм → `200`; неіснуючий id → `404` |
| DELETE | `/api/movies/{id}` | видалити фільм → `204 No Content`; неіснуючий id → `404` |

Приклади `curl` — у [requests.md](requests.md).
