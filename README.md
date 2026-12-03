# 11A_24_Yuliyan_Tsonchev
GoldenSpot
# PhotoSpot & Gear Manager

REST API на Java за **търсене на фотографски локации** (по тагове, сезон, светлина и разстояние) и **подготовка на техниката** за снимачна сесия (статуси, наеми, батерии).

> **Статус:** Фаза 1 — план. Пълният план с диаграмите е в [`docs/plan.md`](docs/plan.md).

## Функционалности

- Управление на локации с тагове, активни месеци и подходяща светлина
- Комбинирано търсене на локации (Specification pattern)
- Инвентар на техника с валидирани преходи между статуси (State pattern)
- Даване и взимане назаем със срок и списък с просрочени
- Сесия: локация + дата + опакована техника и обобщение „готов ли съм“

## Технологии

Java 21 · Spring Boot 3 · PostgreSQL 16 · Flyway · springdoc-openapi · JUnit 5 / AssertJ · Maven · Docker / docker-compose · GitHub Actions

## Архитектура

```mermaid
flowchart TB
    client["Клиент (Swagger UI / Postman)"] -- HTTP/JSON --> api
    subgraph app["Spring Boot приложение"]
        api["api — контролери, DTO, валидация"] --> application["application — use-case услуги, транзакции"]
        application --> domain["domain — модели, Specification, State, портове"]
        infra["infrastructure — JPA адаптери"] -. имплементира портовете .-> domain
    end
    infra -- SQL --> db[("PostgreSQL")]
```

Зависимостите сочат в една посока: `api → application → domain`. Домейнът не зависи от Spring или JPA; базата стои зад интерфейси (портове) и може да се смени без промяна на бизнес логиката.


