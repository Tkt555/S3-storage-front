# Word Cards — Backend (Spring Boot)

Сервер для приложения Word Cards: регистрация/логин и CRUD слов.

## Требования

- JDK 17+
- (Опционально) Gradle для запуска без IDE

## Запуск

### Из командной строки (в папке `backend/`)

**Windows (PowerShell):**
```powershell
.\gradlew.bat bootRun
```

**macOS/Linux:**
```bash
./gradlew bootRun
```

Если Gradle Wrapper ещё не создан:
```bash
gradle wrapper
```
затем снова `.\gradlew.bat bootRun` или `./gradlew bootRun`.

### Из IDE

1. Открой папку `backend` как отдельный проект (IntelliJ IDEA / Eclipse).
2. Дождись синхронизации Gradle.
3. Запусти класс `WordCardsBackendApplication` (Run).

После запуска сервер слушает **http://0.0.0.0:8080**. С эмулятора Android приложение обращается по адресу **http://10.0.2.2:8080/api/**.

## API

- `POST /api/auth/register` — регистрация (body: email, password, displayName?)
- `POST /api/auth/login` — вход (body: email, password)
- `GET /api/words` — список слов (заголовок `Authorization: Bearer <token>`)
- `POST /api/words` — добавить слово (Authorization обязателен)
- `GET /api/words/{id}` — слово по id
- `PUT /api/words/{id}` — обновить слово
- `DELETE /api/words/{id}` — удалить слово

Данные хранятся в памяти; при перезапуске сервера все пользователи и слова сбрасываются.
