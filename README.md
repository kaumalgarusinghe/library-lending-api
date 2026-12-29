# Library Lending API

Student ID: w2181800 — Domain 0: Library Lending — Variant A: overdue fine per day, rate by item type
Personal extension (F9): most popular items — the top N items by number of loans

## How to run

```
./mvnw spring-boot:run
```

Swagger UI: http://localhost:8080/swagger-ui/index.html

Run the tests:

```
./mvnw test
```

The data is stored in memory, so it resets every time the application restarts. Sample data (at least 5 records per entity) loads at start-up.

## Endpoints

| Area | Method and path | Purpose |
|---|---|---|
| Members | GET /members, GET /members/{id} | List and get members |
| Members | POST /members, PUT /members/{id}, DELETE /members/{id} | Create, update, delete |
| Members | GET /members/{id}/loans | All loans of one member |
| Items | GET /items?type=BOOK | List items, optionally filtered by type |
| Items | GET /items/{id}, POST /items, PUT /items/{id}, DELETE /items/{id} | Get, create, update, delete (the body needs "type": BOOK, DVD or JOURNAL) |
| Items | GET /items/popular?limit=3 | Extension: the most borrowed items |
| Reservations | GET /reservations, GET /reservations/{id} | List and get |
| Reservations | POST /reservations, PUT /reservations/{id}, DELETE /reservations/{id} | Create, update, delete |
| Loans | GET /loans, GET /loans/{id} | List and get |
| Loans | POST /loans/borrow?memberId=&itemId= | Borrow an item (key operation) |
| Loans | POST /loans/{id}/return | Return an item and apply the fine |
| Loans | GET /loans/summary | Counts, overdue loans, total fines |

## Business rules and values I chose

- Borrow rule 1: an item that is already on loan returns 409.
- Borrow rule 2: a member with an overdue loan returns 409.
- Loan periods: book [21] days, DVD [7] days, journal [3] days.
- Fine rule (Variant A), selected by `fine.rule` in application.properties:
  - `by-type`: fine per overdue day is [0.50] for a book, [1.00] for a DVD and [0.25] for a journal.
  - `standard`: one flat rate of [0.50] per overdue day for every item.
- Extension: `GET /items/popular` returns the top N items (default 3) by number of loans, ties broken by title; items never borrowed are not listed.
- Errors: 404 for a missing id, 400 for invalid input or a second return, 409 for a broken borrow rule.

## Class diagram

See `docs/class-diagram.png`.


