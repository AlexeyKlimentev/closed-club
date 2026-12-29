# Closed Club — Вход по одноразовому QR-коду

Backend-приложение на Spring Boot для закрытого клуба с входом по одноразовым QR-кодам (UUID), миграциями Flyway и хранением данных в PostgreSQL.

## Стек технологий

- **Java 21**
- **Spring Boot** (Spring Web, Spring Data JPA, Spring Validation)
- **PostgreSQL 17** (Docker Compose)
- **Flyway** (миграции базы данных)
- **MapStruct** (маппинг Entity ↔ DTO)
- **Maven**

## Архитектура проекта

Код разнесён по слоям с соблюдением принципов SOLID; наружу из контроллеров отдаются только DTO:

- `entity` — JPA-сущности `Member` и `QrCode` (связь один-ко-многим `@OneToMany` / `@ManyToOne`)
- `repository` — Spring Data JPA репозитории (`MemberRepository`, `QrCodeRepository`)
- `dto` — `record`-классы для входящих запросов, ответов и ошибок
- `mapper` — MapStruct-мапперы (`MemberMapper`, `QrCodeMapper`, `ClubEntryMapper`)
- `service` — бизнес-логика (`MemberService`, `QrCodeService`, `ClubEntryService`)
- `controller` — версионированные REST-контроллеры `/api/v1/...` (`MemberController`, `QrCodeController`, `ClubEntryController`)
- `exception` — доменные исключения (`MemberNotFoundException`, `QrCodeNotFoundException`, `QrCodeAlreadyExistsException`, `InvalidQrCodeException`) и глобальный обработчик `GlobalExceptionHandler` (`@RestControllerAdvice`)

## Миграции базы данных

Схема БД и начальные данные управляются через **Flyway** (`src/main/resources/db/migration/`):
- `V1__create_tables.sql` — создание таблиц `members` и `qr_codes` со связью `1 : N` и `ON DELETE CASCADE`
- `V2__insert_initial_data.sql` — наполнение таблиц начальными участниками и их QR-кодами

Hibernate работает в режиме `spring.jpa.hibernate.ddl-auto=validate` и проверяет соответствие JPA-сущностей схеме из миграций.

## Запуск проекта

### 1. Поднять PostgreSQL в Docker

```bash
docker compose up -d
```

Параметры подключения по умолчанию (`application.properties`):
- URL: `jdbc:postgresql://localhost:5432/closed_club`
- Пользователь / пароль: `postgres` / `postgres`

### 2. Запустить приложение

Запустите `ClosedClubApplication` из IDE или через Maven:

```bash
mvn spring-boot:run
```

При старте Flyway автоматически применит миграции `V1` и `V2`. Приложение будет доступно по адресу `http://localhost:8080`.

## REST API (`/api/v1`)

### Вход в клуб по одноразовому QR-коду

- **`POST /api/v1/entry`** — проверка QR-кода:
  - Если `UUID` найден в базе: возвращает `200 OK` с ФИО участника и новым `newCode`; старый код перезаписывается в БД и больше не сработает.
  - Если `UUID` не найден: возвращает `403 Forbidden`.

Пример запроса:
```json
{
  "code": "7b9db6a6-845e-48e1-9b7d-4db8e0562254"
}
```

Пример ответа (`200 OK`):
```json
{
  "lastName": "Иванов",
  "firstName": "Иван",
  "middleName": "Иванович",
  "newCode": "d550cba6-cefe-433b-8e57-57eaa09e1a5d"
}
```

### Участники (`/api/v1/members`)

| Метод | URL | Описание | Статус |
| --- | --- | --- | --- |
| `GET` | `/api/v1/members` | Получить всех участников | `200 OK` |
| `GET` | `/api/v1/members/{id}` | Получить участника по ID | `200 OK` / `404` |
| `POST` | `/api/v1/members` | Добавить участника | `201 Created` |
| `PUT` | `/api/v1/members/{id}` | Обновить данные участника | `200 OK` / `404` |
| `DELETE` | `/api/v1/members/{id}` | Удалить участника (и его QR-коды) | `204 No Content` / `404` |

Пример тела для `POST` / `PUT`:
```json
{
  "lastName": "Смирнов",
  "firstName": "Алексей",
  "middleName": "Сергеевич"
}
```

### QR-коды (`/api/v1/qr-codes`)

| Метод | URL | Описание | Статус |
| --- | --- | --- | --- |
| `GET` | `/api/v1/qr-codes` | Получить все QR-коды | `200 OK` |
| `GET` | `/api/v1/qr-codes/{id}` | Получить QR-код по ID | `200 OK` / `404` |
| `GET` | `/api/v1/qr-codes/member/{memberId}` | Получить все QR-коды участника | `200 OK` / `404` |
| `POST` | `/api/v1/qr-codes` | Создать QR-код (если `code` не передан, UUID генерируется автоматически) | `201 Created` |
| `PUT` | `/api/v1/qr-codes/{id}` | Изменить владельца или UUID кода | `200 OK` / `404` |
| `DELETE` | `/api/v1/qr-codes/{id}` | Удалить QR-код | `204 No Content` / `404` |

Пример тела для `POST` / `PUT`:
```json
{
  "memberId": 1
}
```
