# Приклади запитів до MovieStore API (повний CRUD)

Запустіть застосунок (`./mvnw spring-boot:run` або клас `MoviestoreApplication` в IDE),
потім виконайте запити. Сховище в пам'яті — після перезапуску дані повертаються до сидера.

## 1. Перелік фільмів (картки)

```bash
curl http://localhost:8080/api/movies
```

Очікувано: `200 OK`, масив карток `{ id, title, director, price, posterUrl }`.

## 2. Перелік із фільтром за жанром

```bash
curl "http://localhost:8080/api/movies?genre=Драма"
```

Очікувано: `200 OK`, лише фільми цього жанру (без урахування регістру).
Невідомий жанр → порожній масив `[]`.

## 3. Один фільм з деталями

```bash
curl http://localhost:8080/api/movies/1
```

Очікувано: `200 OK`, об'єкт
`{ id, title, director, price, year, durationMinutes, posterUrl, description, genre }`.

## 4. Неіснуючий фільм → 404

```bash
curl -i http://localhost:8080/api/movies/999
```

Очікувано: статус `404 Not Found`.

## 5. Створити фільм (POST → 201 Created)

```bash
curl -i -X POST http://localhost:8080/api/movies \
  -H "Content-Type: application/json" \
  -d '{"title":"Будинок «Слово»","director":"Тарас Томенко","price":169.00,"year":2021,"durationMinutes":125,"posterUrl":"/posters/budynok-slovo.jpg","description":"Історія письменників, яких заселили в харківський будинок «Слово».","genre":"Драма"}'
```

Очікувано: `HTTP/1.1 201` і JSON створеного фільму з призначеним сервером `id`.

## 6. Оновити фільм (PUT → 200 OK)

```bash
curl -i -X PUT http://localhost:8080/api/movies/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Тіні забутих предків (реставрація)","director":"Сергій Параджанов","price":189.00,"year":1965,"durationMinutes":97,"posterUrl":"/posters/tini-zabutykh-predkiv.jpg","description":"Відреставрована версія класики українського кіно.","genre":"Драма"}'
```

Очікувано: `HTTP/1.1 200` і JSON оновленого фільму.

## 7. Оновити неіснуючий фільм → 404

```bash
curl -i -X PUT http://localhost:8080/api/movies/999 \
  -H "Content-Type: application/json" \
  -d '{"title":"X","director":"Y","price":1,"genre":"Драма"}'
```

Очікувано: `HTTP/1.1 404`.

## 8. Видалити фільм (DELETE → 204 No Content)

```bash
curl -i -X DELETE http://localhost:8080/api/movies/2
```

Очікувано: `HTTP/1.1 204` (без тіла).

## 9. Видалити неіснуючий фільм → 404

```bash
curl -i -X DELETE http://localhost:8080/api/movies/999
```

Очікувано: `HTTP/1.1 404`.
