# Автотесты: python.org и Wikipedia (Android)

Java, Maven, TestNG, Selenium, Appium. Page Object.

## Что проверяется
Сайт: элементы главной, меню (3 раздела), поиск, поиск без результатов.

Wikipedia: главный экран, поиск и заголовок статьи, прокрутка, русский язык.

## Что нужно
- JDK 11+, Maven, Chrome
- Node.js, Android Studio (эмулятор с английским языком), переменная ANDROID_HOME
- Appium:

      npm install -g appium
      appium driver install uiautomator2

- APK: https://releases.wikimedia.org/mobile/android/wikipedia/stable/
  положить в `apk/wikipedia.apk`

## Запуск
Сайт:

    mvn test "-Dsuite=testng-web.xml"

Мобильные (сначала запустить эмулятор и `appium`):

    mvn test "-Dsuite=testng-mobile.xml"

Всё сразу: `mvn test`

Параметры: `-Dheadless=true`, `-Ddevice.name=...`, `-Dapk.path=...`

## Отчёты
`target/surefire-reports/index.html`

## Проверено на
Браузер: Google Chrome 159.0.8154.113, Windows 11 24H2

Устройство: Pixel 9 Pro API 35
