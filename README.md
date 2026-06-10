# RegistrationApp — Задача 20

Мобильное приложение на Kotlin, состоящее из трёх Activity.

## Описание экранов

### Activity 1 — Регистрация (MainActivity)
- Три поля ввода: Email, Имя, Фамилия
- Кнопка **Registration** / **Login**
- При повторном запуске приложения данные восстанавливаются из SharedPreferences и кнопка меняет надпись на **Login**
- Макет: **ConstraintLayout**

### Activity 2 — Профиль (ProfileActivity)
- Два TextView: Имя и Фамилия, Email (данные переданы через Intent)
- Отображение учебной информации после возврата из третьей Activity
- Кнопка перехода к третьей Activity
- Макет: **TableLayout** внутри LinearLayout

### Activity 3 — Учебная информация (StudyActivity)
- Три поля ввода: Курс, Специальность, Номер группы
- Кнопка **OK** — возвращает данные во вторую Activity
- Макет: **ConstraintLayout**

## Сохранение данных
Данные регистрации (email, имя, фамилия) сохраняются через **SharedPreferences** и восстанавливаются при повторных запусках приложения.

## Поток данных
```
MainActivity → (Intent) → ProfileActivity → (startActivityForResult) → StudyActivity
                                          ← (setResult + finish)      ←
```

## Скриншоты

### Activity 1 — Регистрация

| Пустая форма | Заполненная форма |
|:---:|:---:|
| ![Регистрация — пустая](screenshots/screen1_registration_empty.jpg) | ![Регистрация — заполненная](screenshots/screen2_registration_filled.jpg) |

### Activity 2 — Профиль

| Без учебной информации | С учебной информацией |
|:---:|:---:|
| ![Профиль — без данных](screenshots/screen3_profile_empty.jpg) | ![Профиль — с данными](screenshots/screen6_study_filled.jpg) |

### Activity 3 — Учебная информация

| Пустая форма | Заполненная форма |
|:---:|:---:|
| ![Учёба — пустая](screenshots/screen5_study_empty.jpg) | ![Учёба — заполненная](screenshots/screen4_profile_with_data.jpg) |

## Запуск
1. Открыть папку проекта в Android Studio
2. Дождаться синхронизации Gradle
3. Запустить на эмуляторе или устройстве (minSdk 24)
