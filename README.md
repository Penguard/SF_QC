# Тестирование сервисов и приложений: UI-тесты The Internet и Wikipedia

Итоговый проект содержит две группы тестов TestNG. Группа `web` проверяет [The Internet](https://the-internet.herokuapp.com/) через Selenium WebDriver. Группа `mobile` проверяет Android-приложение Wikipedia через Appium и UiAutomator2.

## Окружение

Для обеих групп нужны JDK 17 или 21 и Maven 3.9. Проверить установку можно командами `java -version` и `mvn -version`. Переменная `JAVA_HOME` должна указывать на каталог JDK. Все команды Maven выполняются в каталоге с `pom.xml`.

Maven загружает Selenium 4.27.0, Appium Java Client 9.4.0 и TestNG 7.11.0 при первой сборке. Версии модулей Selenium согласованы через Selenium BOM. Тесты запускает Maven Surefire.

## Веб-тесты

Установите Google Chrome и убедитесь, что сайт доступен. Драйвер подбирает Selenium Manager. При первом запуске нужен доступ в интернет.

```shell
mvn test
```

Чтобы запустить Chrome без окна, выполните команду в терминале.

```shell
mvn test "-Dheadless=true"
```

| Сценарий | Ожидаемый результат |
| --- | --- |
| Открыть Add/Remove Elements, добавить два элемента и поочерёдно удалить их | Заголовок соответствует разделу. В списке последовательно 0, 2, 1 и 0 элементов |
| Выбрать пункт в Dropdown | Для значения 1 выбран Option 1, для 2 выбран Option 2 |
| Разблокировать поле в Dynamic Controls, ввести Selenium и снова заблокировать | После блокировки текст сохраняется |
| Ввести TestNG в JS Prompt и подтвердить | На странице появляется `You entered: TestNG` |
| Отменить JS Confirm | На странице появляется `You clicked: Cancel` |

Тест списка использует `@DataProvider`. Пять сценариев дают шесть запусков. Для каждого запуска открывается новая сессия Chrome.

## Мобильные тесты

Используйте отдельный тестовый эмулятор. **В начале прогона Appium очищает данные Wikipedia**, включая историю и локальные настройки. На устройстве с личными данными тесты запускать не следует.

1. Установите Node.js 22 или 24 с npm и Android Studio. В SDK Manager установите Android SDK Platform-Tools, Android SDK Build-Tools и Android Emulator. Скопируйте путь из поля Android SDK Location в переменную `ANDROID_HOME`. В Windows добавьте `%ANDROID_HOME%\platform-tools` в `Path` и откройте новый терминал.
2. В Device Manager создайте телефон с Android 9 (API 28, x86_64). Запустите его, выберите **English (United States)** как единственный язык системы и разблокируйте экран. Выполните `adb devices`. Устройство должно иметь статус `device`.
3. Скачайте [официальный APK Wikipedia 2.7.50527](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50527-r-2025-03-26.apk) и выполните команду из каталога загрузки. Если идентификатор эмулятора другой, замените `emulator-5554` в командах ADB и передайте тот же идентификатор в `-Dudid` при запуске Maven.

   ```shell
   adb -s emulator-5554 install --no-streaming -r wikipedia-2.7.50527-r-2025-03-26.apk
   ```

4. Установите Appium и драйвер один раз. В Windows команды можно выполнять в cmd. Если PowerShell блокирует сценарии, используйте `npm.cmd` и `appium.cmd`.

   ```shell
   npm install -g appium@2.19.0
   appium driver install uiautomator2@4.2.9
   appium driver list --installed
   ```

5. Запустите сервер и оставьте терминал открытым.

   ```shell
   appium --address 127.0.0.1 --port 4723
   ```

6. Во втором терминале откройте каталог проекта и запустите мобильную группу.

   ```shell
   mvn test "-Dgroups=mobile" "-Dudid=emulator-5554"
   ```

Используйте указанную версию APK и английский интерфейс. Тесты сверяют текст на экране с английскими надписями. Appium запускает установленный пакет `org.wikipedia` через `.main.MainActivity`. Тесты пропускают экран приветствия и открывают главный экран перед каждым сценарием.

| Сценарий | Ожидаемый результат |
| --- | --- |
| Открыть главную страницу | Выбрана вкладка Explore, строка поиска доступна |
| Перейти на вкладку Search при пустой истории | Видно сообщение No recently viewed articles |
| Ввести Java и нажать кнопку очистки | Поле возвращается в исходное состояние, снова видна панель недавних запросов |
| В More → Settings отключить Show link previews и повторно открыть настройки | Предпросмотр ссылок остаётся выключенным |

## Параметры запуска

| Параметр Maven | По умолчанию | Назначение |
| --- | --- | --- |
| `-Dgroups` | `web` | Группа TestNG. Допустимы `web`, `mobile` и `web,mobile` |
| `-Dheadless` | `false` | Запуск Chrome без окна |
| `-Dchrome.binary` | Автопоиск | Путь к исполняемому файлу Chrome |
| `-Dudid` | `emulator-5554` | Идентификатор из `adb devices` |
| `-Dappium.url` | `http://127.0.0.1:4723` | Адрес сервера Appium |

Для совместного запуска подготовьте оба окружения, запустите сервер Appium и выполните команду из корня проекта.

```shell
mvn clean test "-Dgroups=web,mobile"
```

## Проверенное окружение

| Компонент | Версия или конфигурация |
| --- | --- |
| Сборка | Linux x86_64, OpenJDK 21.0.13.1, Maven 3.9.9 |
| Браузер | Chrome for Testing (Headless Shell) и ChromeDriver 131.0.6778.204 |
| Устройство | Эмулятор Android 9, API 28, x86_64, 540 × 960, English (United States) |
| Приложение | Wikipedia 2.7.50527-r-2025-03-26 |
| Сервер | Node.js 24.24.0, Appium 2.19.0, UiAutomator2 4.2.9 |

При проверке использовался локальный ChromeDriver. Если драйвер уже скачан, его путь можно передать явно, например `mvn test "-Dwebdriver.chrome.driver=C:\tools\chromedriver.exe"`.

## Структура и отчёты

В `src/test/java/pages` находятся классы страниц и экранов с локаторами, действиями и явными ожиданиями. В `src/test/java/tests` находятся сценарии, проверки и настройка драйверов. В обоих каталогах есть пакеты `web` и `mobile`.

После запуска откройте `target/surefire-reports/index.html`. В этом же каталоге находятся краткий отчёт `emailable-report.html` и XML-файлы с результатами. Команда `mvn clean` удаляет каталог `target`.

В каталоге `reports` сохранены примеры отчётов TestNG. Откройте скачанные HTML-файлы в браузере.

| Отчёт | Пройдено | Ошибок | Пропущено |
| --- | ---: | ---: | ---: |
| [Веб-тесты](reports/web.html) | 6 | 0 | 0 |
| [Wikipedia](reports/mobile.html) | 4 | 0 | 0 |
| [Совместный запуск](reports/all.html) | 10 | 0 | 0 |
