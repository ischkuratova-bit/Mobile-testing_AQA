# Mobile testing (AQA)

Проект демонстрирует автотесты для Android-приложений с помощью Espresso. Взаимодействие с UI-элементами, создание стабильных тестов, настройка параметров запуска и работа с эмуляторами через встроенный инструментарий фреймворка.


## Цель проекта

Покрыть основные пользовательские сценарии Android-приложения автотестами, демонстрирующими различные возможности фреймворка Espresso:
- Проверку отображения Snackbar/Toast сообщений
- Валидацию навигации между `Activity` через `Intent`
- Тестирование `Toolbar` и Overflow-меню
- Проверку переходов между `Fragment`
- Тестирование поведения приложения при смене ориентации экрана

## Стек технологий

| Технология | Назначение |
| :--- | :--- |
| **Kotlin** | Язык написания исходного приложения |
| **Java** | Язык написания тестов |
| **Espresso** | Фреймворк для UI-тестирования Android |
| **JUnit 4** (`AndroidJUnit4`) | Тестовый раннер |
| **Espresso Intents** | Проверка навигации между Activity |
| **Navigation Component** | Навигация между Fragment внутри приложения |
| **ViewBinding** | Работа с View в Activity/Fragment |
| **ActivityScenarioRule** | Управление жизненным циклом Activity в тестах |
| **AndroidX Test** | Современная библиотека для тестирования Android |


---


## Структура проекта
```
app/src/
├── main/                                              # Исходный код приложения (Kotlin)
│   ├── AndroidManifest.xml                            # Манифест приложения
│   ├── java/com/example/espressoappformentoring/
│   │   ├── MainActivity.kt                            # Главная Activity с Toolbar, FAB, Navigation
│   │   ├── SecondActivity.kt                          # Вторая Activity (открывается по Intent)
│   │   ├── FirstFragment.kt                           # Первый Fragment (стартовый экран навигации)
│   │   └── SecondFragment.kt                          # Второй Fragment (переход по Navigation)
│   └── res/
│       ├── layout/                                    # XML-разметки экранов
│       ├── menu/                                      # Меню Toolbar (menu_main.xml)
│       └── navigation/                                # Graph навигации между Fragment
│
└── androidTest/                                       # Инструментальные UI-тесты (Java)
    └── java/com/example/espressoappformentoring/
        ├── ExampleInstrumentedTest.java               # Тест ввода текста и смены ориентации
        ├── ToastTest.java                             # Тест Snackbar-сообщения
        ├── IntentTest.java                            # Тест навигации между Activity
        ├── ToolbarTest.java                           # Тест Overflow-меню в Toolbar
        └── TransitionTest.java                        # Тест переходов между Fragment
```

## О тестируемом приложении

Приложение представляет собой демо-проект с несколькими экранами и типичными UI-элементами:

### Экраны и навигация
- **MainActivity** — главный экран с `Toolbar`, `FAB` (Floating Action Button) и `NavHostFragment`.
- **FirstFragment** — стартовый фрагмент с кнопками перехода на второй фрагмент и в `SecondActivity`.
- **SecondFragment** — второй фрагмент с кнопкой возврата и интерактивным `TextView`.
- **SecondActivity** — отдельная Activity, открывающаяся по `Intent`.

### Ключевые UI-элементы
- **Toolbar** с Overflow-меню (пункт "Settings")
- **FAB** — при клике показывает Snackbar с текстом `"May be some teast text"`
- **Navigation Component** — переходы между `FirstFragment` ↔ `SecondFragment`
- **Intent-навигация** — переход из `FirstFragment` в `SecondActivity`
- **Поле ввода** (`edit_text`) и текстовая метка (`text_view`) для проверки смены ориентации

---


## Описание тестов

### 1. `ToastTest` — Проверка Snackbar-сообщения
Тестирует отображение Snackbar после клика на **FAB**.
- **Шаги:**
    1. Клик по кнопке `R.id.fab`.
    2. Проверка, что Snackbar с текстом `"May be some teast text"` отображается.
- **Особенность:** Используется прямая проверка `withText(...)` без `inRoot()`, т.к. Snackbar — это обычный View в дереве.

### 2. `IntentTest` — Проверка навигации между Activity
Тестирует переход из `MainActivity` (точнее, из `FirstFragment`) в `SecondActivity`.
- **Шаги:**
    1. Проверка отображения кнопки `switchActivityButton`.
    2. Клик по кнопке.
    3. Проверка через `intended(hasComponent(SecondActivity.class.getName()))`.
- **Особенность:** `Intents.init()` в `@Before` и `Intents.release()` в `@After` обязательны.

### 3. `ToolbarTest` — Тест Overflow-меню
Тестирует открытие и закрытие меню "три точки" в `Toolbar`.
- **Шаги:**
    1. Открытие меню через `openActionBarOverflowOrOptionsMenu()`.
    2. Проверка отображения пункта `"Settings"`.
    3. Закрытие меню через `pressBack()`.
    4. Проверка, что пункт меню больше не отображается (`doesNotExist()`).

### 4. `TransitionTest` — Переходы между фрагментами
Тестирует навигацию между `FirstFragment` и `SecondFragment` через Navigation Component.
- **Шаги:**
    1. Проверка отображения `button_first`.
    2. Клик по кнопке перехода.
    3. Проверка отображения `button_second`.
    4. Возврат назад через `pressBack()`.
    5. Проверка возврата на первый экран.

### 5. `ExampleInstrumentedTest` — Ввод текста и смена ориентации
Тестирует поведение приложения при вводе текста и повороте экрана.
- **Шаги:**
    1. Ввод текста `"Привет, Espresso!"` в поле `edit_text`.
    2. Проверка отображения текста.
    3. Смена ориентации на **Landscape** через `setRequestedOrientation()`.
    4. Проверка, что текст в `text_view` сброшен (пересоздание Activity).
    5. Возврат ориентации в **Portrait**.

---


## Требования

- **Android Studio** (рекомендуется последняя стабильная версия)
- **JDK 11+**
- **Android SDK** (API 21+)
- Эмулятор Android или физическое устройство с включённым режимом разработчика

---

## Запуск тестов

### Через Android Studio
1. Откройте проект в Android Studio.
2. В панели `Project` перейдите в директорию `app/src/androidTest/java/...`.
3. Кликните правой кнопкой по нужному тестовому классу → **Run 'ClassName'**.

### Через Gradle (командная строка)
```bash
# Запуск всех инструментальных тестов
./gradlew connectedAndroidTest

# Запуск конкретного тестового класса
./gradlew connectedAndroidTest \
  -Pandroid.testInstrumentationRunnerArguments.class=com.example.espressoappformentoring.ToastTest
```
## Результаты
Отчёты о выполнении тестов сохраняются в:
app/build/reports/androidTests/connected/
