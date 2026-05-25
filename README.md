# Playlist Maker

Playlist Maker — Android-приложение для поиска музыки, создания плейлистов и управления избранными треками.

## Функциональность

- Поиск треков через iTunes API
- Просмотр информации о треке:
  - обложка
  - исполнитель
  - альбом
  - жанр
  - страна
  - длительность
  - год релиза
- Добавление треков в избранное
- Создание и редактирование плейлистов
- Добавление и удаление треков из плейлистов
- История поиска
- Поддержка тёмной и светлой темы

## Технологии

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- StateFlow
- Retrofit
- Gson
- Room
- Coil
- DataStore Preferences
- Navigation Compose
- Kotlin Coroutines
- KSP

## Версии

- Android Studio: Meerkat | 2024.3.1
- Kotlin: 2.0.21
- minSdk: 29
- targetSdk: 36
- compileSdk: 36

## Структура проекта

```text
app/src/main/java/com/practicum/myapplication

├── data
│   ├── db
│   ├── datastore
│   ├── dto
│   ├── network
│   └── storage
│
├── domain
│   └── model
│
└── ui
    ├── favorites
    ├── playlists
    ├── search
    ├── settings
    ├── trackdetails
    └── theme
```

## Сборка и запуск

1. Клонировать репозиторий:

```bash
git clone <repo-url>
```

2. Открыть проект в Android Studio.

3. Дождаться загрузки Gradle-зависимостей.

4. Подключить Android-устройство или запустить эмулятор.

5. Нажать Run ▶ для сборки и запуска приложения.

## Возможности приложения

### Поиск
- Поиск музыки через API
- Сохранение истории поиска
- Очистка истории

### Избранное
- Сохранение понравившихся треков
- Просмотр списка избранных треков

### Плейлисты
- Создание плейлистов
- Добавление описания и обложки
- Добавление и удаление треков

## Минимальные требования

- Android 10+
- minSdk 29
- compileSdk 36

## Автор

Фуфаев Никита