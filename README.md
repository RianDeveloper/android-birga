# Birga Currency

Android-приложение для отображения курсов валют. Написано на **Kotlin** с **Jetpack Compose**, архитектура **MVVM**.

## Возможности

- Загрузка актуальных курсов валют с API [cbr-xml-daily.ru](https://www.cbr-xml-daily.ru/)
- Поиск валюты по коду или названию
- Отображение курса в рублях и изменения за день
- Живые часы времени последнего обновления экрана
- Дизайн-система в отдельном Gradle-модуле `:designsystem`

## Требования

- Android Studio Ladybug (2024.2.1) или новее
- JDK 17
- Android SDK 35
- Эмулятор или устройство с API 24+

## Архитектура

```
app/
├── domain/          # Модели и интерфейсы репозиториев
├── data/            # Retrofit API, DTO, реализация репозитория
├── presentation/    # ViewModel, Compose UI
└── di/              # AppContainer (ручная сборка зависимостей)

designsystem/        # Тема и UI-компоненты (BirgaTheme, BirgaCurrencyCard, …)
```

### MVVM

- **Model**: `CurrencyRate`, `CurrencyRepository`
- **View**: `CurrencyScreen` (Compose)
- **ViewModel**: `CurrencyViewModel` с `StateFlow<CurrencyUiState>`

### Сетевой слой

- **Retrofit** + **Gson** для API ЦБ РФ
- Endpoint: `GET https://www.cbr-xml-daily.ru/daily_json.js`
- Сетевые вызовы выполняются в `Dispatchers.IO`
- ViewModel использует `viewModelScope` для корутин

## Модули

| Модуль | Описание |
|--------|----------|
| `:app` | Основное приложение |
| `:designsystem` | Дизайн-система: цвета, типографика, компоненты |

## Структура проекта

```
birga/
├── app/                 # Android Application
├── designsystem/        # Android Library (дизайн-система)
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

