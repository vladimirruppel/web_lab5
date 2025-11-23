# Notes App - Mobile Lab 5

Мобильное приложение для управления заметками на Kotlin (Android).

## Описание

Это приложение представляет собой мобильный клиент для REST API системы управления заметками, разработанной в ЛР 3 и 4.

### Функциональность

- ✅ Просмотр списка всех заметок
- ✅ Добавление новой заметки
- ✅ Редактирование существующей заметки
- ✅ Удаление заметки
- ✅ Синхронизация с REST API (http://localhost:3000)

## Технологический стек

- **Язык:** Kotlin
- **Framework:** Android (API 24+)
- **HTTP Client:** Retrofit + OkHttp
- **JSON парсинг:** Gson
- **UI:** Material Design (AppCompat)

## Структура проекта

```
mobile_lab5/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── kotlin/
│   │       │   └── com/example/notesapp/
│   │       │       ├── ui/
│   │       │       │   ├── MainActivity.kt
│   │       │       │   ├── AddEditNoteActivity.kt
│   │       │       │   └── NotesAdapter.kt
│   │       │       ├── data/
│   │       │       │   ├── NotesApi.kt
│   │       │       │   └── RetrofitClient.kt
│   │       │       └── models/
│   │       │           └── Note.kt
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_add_edit_note.xml
│   │       │   │   └── item_note.xml
│   │       │   ├── drawable/
│   │       │   │   └── note_background.xml
│   │       │   ├── values/
│   │       │   │   ├── colors.xml
│   │       │   │   ├── strings.xml
│   │       │   │   └── themes.xml
│   │       │   └── xml/
│   │       │       ├── backup_rules.xml
│   │       │       └── data_extraction_rules.xml
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Требования

- Android Studio 2023.1 или выше
- JDK 11 или выше
- Android SDK API 34 (можно использовать более низкие версии, но требуется минимум API 24)
- Emulator или физический Android-устройство

## Установка и запуск

### 1. Подготовка Backend

Убедитесь, что REST API (rest_lab4) запущен:

```bash
cd ../rest_lab4
npm install
npm run dev
# Сервер должен работать на http://localhost:3000
```

### 2. Настройка подключения

**Для Android Emulator (по умолчанию):**
- API уже настроена на `http://10.0.2.2:3000`

**Для физического устройства:**
1. Откройте `app/src/main/kotlin/com/example/notesapp/data/RetrofitClient.kt`
2. Замените `BASE_URL` на IP адрес вашего компьютера:
```kotlin
private const val BASE_URL = "http://YOUR_COMPUTER_IP:3000"
```

### 3. Сборка и запуск

В Android Studio:
1. File → Open → Выберите папку `mobile_lab5`
2. Дождитесь синхронизации Gradle
3. Run → Run 'app' (или нажмите Shift+F10)

Или через командную строку:

```bash
cd mobile_lab5
./gradlew build
./gradlew installDebug
```

## API Endpoints

Приложение использует следующие REST endpoints:

- `GET /notes` - Получить все заметки
- `GET /notes/{id}` - Получить одну заметку
- `POST /notes` - Создать заметку
  ```json
  {
    "title": "Заголовок",
    "content": "Содержание"
  }
  ```
- `PUT /notes/{id}` - Обновить заметку
- `DELETE /notes/{id}` - Удалить заметку

## Возможные проблемы

### Приложение не может подключиться к серверу

1. Проверьте, что REST API запущен на `http://localhost:3000`
2. Если используется Emulator, убедитесь, что используется `http://10.0.2.2:3000`
3. Для физического устройства используйте IP адрес компьютера вместо `localhost`

### Ошибка при сборке

1. Обновите Android Studio
2. Пересинхронизируйте Gradle: File → Sync Now
3. Очистите кэш: Build → Clean Project

## Автор

Vladimir Ruppel | ЛР 5 - Мобильное приложение для управления заметками
