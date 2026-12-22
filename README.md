# ClothesApp — «Что надеть»

Android-приложение в белых тонах: вводите температуру по Цельсию, и оно советует, что надеть сегодня на голову, шею, туловище, руки, ноги и какую выбрать обувь.

- Ввод температуры с клавиатуры, кнопками − / + или ползунком (от −50 до +50 °C). Кнопка «± сменить знак» ставит минус, если на клавиатуре его нет.
- Цвет акцента меняется с температурой: синий в мороз, зелёный в мягкую погоду, оранжевый и красный в жару.
- Работает без интернета, разрешения не нужны.

## Сборка

GitHub Actions (`.github/workflows/build.yml`) на каждый push в `main` запускает тесты, делает скриншоты экрана и собирает APK. Готовый файл лежит в артефакте **ClothesApp-1.0-apk**, скриншоты в **ClothesApp-screenshots**.

Локально: `./gradlew assembleDebug` (нужен Android SDK), APK появится в `app/build/outputs/apk/debug/`.

## Код

- `app/src/main/java/com/clothesapp/ClothesAdvisor.kt` — правила подбора одежды по температуре.
- `app/src/main/java/com/clothesapp/ui/ClothesScreen.kt` — экран на Jetpack Compose.
- `app/src/main/java/com/clothesapp/ui/ClothesIcons.kt` — значки одежды.
