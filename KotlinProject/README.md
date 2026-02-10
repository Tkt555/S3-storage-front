# Word Cards — приложение для изучения английских слов

Мобильное приложение на Kotlin (Android) для изучения английских слов с карточками. Реализована архитектура MVVM, работа с сетью (Retrofit), DI (Hilt), навигация через Bottom Navigation и поддержка светлой/тёмной темы.

## Требования

- Android Studio Hedgehog (2023.1.1) или новее
- JDK 17
- Android SDK 34
- Минимальная версия Android: API 26

## Сборка и запуск

1. Клонируйте репозиторий:
   ```bash
   git clone <url репозитория>
   cd KotlinProject
   ```

2. Откройте проект в Android Studio и дождитесь синхронизации Gradle.

3. Создайте Gradle Wrapper (если нет папки `gradle/wrapper`):
   ```bash
   gradle wrapper
   ```

4. Подключите устройство или запустите эмулятор, затем:
   ```bash
   ./gradlew installDebug
   ```
   или нажмите **Run** в Android Studio.

5. **Бэкенд:** в проекте есть готовый Spring Boot сервер в папке **`backend/`**. Запусти его (см. `backend/README.md`), затем приложение сможет регистрироваться и работать со словами. Адрес по умолчанию для эмулятора: `http://10.0.2.2:8080/api/` (меняется в `app/.../di/AppModule.kt`).

## Запуск как реального приложения (продакшен)

Инструкции по подписанию, сборке AAB/APK и публикации в Google Play — в файле **[DEPLOYMENT.md](DEPLOYMENT.md)**.

## Архитектура (MVVM)

- **data** — работа с данными: DTO, Retrofit API, маппинг DTO ↔ Domain, репозитории, локальное хранение (SessionManager, ThemePreferences).
- **domain** — бизнес-логика: модели (Word, WordInput, AuthResult), интерфейсы репозиториев, use cases (GetWords, CreateWord, DeleteWord, Login, Register).
- **presentation** — UI (Jetpack Compose) и ViewModel: экраны (список слов, форма добавления, профиль, логин/регистрация), навигация, тема.
- **di** — Hilt-модули: предоставление Retrofit, API, репозиториев, SessionManager, ThemePreferences.

Состояние экранов хранится во ViewModel через `StateFlow`; при повороте экрана данные не теряются.

## Экраны

1. **Words** — список слов (карточки), загрузка/ошибка, удаление.
2. **Add word** — форма: английское/русское слово, транскрипция и пример (опционально), отправка на сервер.
3. **Profile** — статический экран: переключатель тёмной темы, статус входа, выход / переход к логину.

Дополнительно: **Login** и **Register** с валидацией (email, пароль, подтверждение пароля).

## Навигация

- Bottom Navigation между экранами Words, Add word, Profile.
- Navigation Compose с анимациями переходов.
- Активный экран подсвечивается в Bottom Bar.

## Сеть и бэкенд (Spring)

- **Retrofit** для HTTP; DTO для запросов/ответов; маппинг в domain-модели в репозиториях.
- Обработка состояний: загрузка (`isLoading`), успех (данные в state), ошибка (сообщение в UI).
- Ожидаемые endpoints (базовый путь `/api/`):
  - `GET /words` — список слов (заголовок `Authorization: Bearer <token>` при необходимости).
  - `POST /words` — создание слова (body: `WordRequestDto`).
  - `DELETE /words/{id}` — удаление слова.
  - `POST /auth/login` — логин (email, password).
  - `POST /auth/register` — регистрация (email, password, displayName опционально).

Формат DTO см. в пакете `data.dto`.

## Технологии

- Kotlin, Jetpack Compose, Material 3
- Hilt (Dependency Injection)
- Retrofit, Gson, OkHttp
- Navigation Compose, ViewModel, StateFlow
- Coroutines
- JUnit 4, Kotlin Coroutines Test, Mockk — unit-тесты (use case, ViewModel)

## Дизайн

- Цвета: белый, розовый, нежно-жёлтый/бежевый, акцентные оттенки (см. `presentation/theme/Color.kt`).
- Поддержка светлой и тёмной темы (переключатель в профиле).
- Без эмодзи в функциональных элементах; иконки — Material Icons.

## Тесты

Запуск unit-тестов:

```bash
./gradlew testDebugUnitTest
```

Тесты покрывают сценарии успеха/ошибки для use case и загрузки слов во ViewModel.

## Публикация на GitHub

- Репозиторий структурирован по пакетам (data, domain, presentation, di).
- Коммиты с осмысленными сообщениями (например: "Add Words screen and ViewModel", "Add Hilt DI and network layer").
- README содержит описание проекта, инструкции по сборке, архитектуре и технологиям.

---

При необходимости измените `BASE_URL` в `di/AppModule.kt` под ваш Spring backend и убедитесь, что CORS и маршруты настроены для мобильного клиента.
