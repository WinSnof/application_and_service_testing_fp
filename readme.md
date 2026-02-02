# UI Automation Project: SauceDemo (Web) & Wikipedia (Mobile)

Проект по автоматизации тестирования, включающий веб-тесты (Selenium) и мобильные тесты (Appium). Проект построен на Java с использованием паттерна Page Object Model (POM).

---

## 🛠 Общие системные требования
1. **Java JDK 11 или выше** (убедитесь, что `JAVA_HOME` настроен).
2. **Maven** (для управления зависимостями и сборки).
3. **IDE** (IntelliJ IDEA рекомендуется).

---

## 🖥 Часть 1: Веб-тестирование (SauceDemo)

### 1. Подготовка окружения
* **Браузер:** Установите Google Chrome (актуальная версия).
* **Драйвер:** В проекте используется `WebDriverManager`, поэтому скачивать `chromedriver.exe` вручную не нужно — он подгрузится автоматически.

### 2. Зависимости (Maven)
В файле `pom.xml` должны быть подключены:
* `selenium-java`
* `testng`
* `webdrivermanager`

### 3. Запуск тестов
Для установки всех зависимостей и запуска веб-сценариев выполните:
```bash
mvn clean install
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml
```
Наглядная демонстрация запуска тестов:

https://github.com/user-attachments/assets/22619a5e-bc3d-444a-ac83-d4973b66c7a6




## 📱 Часть 2: Мобильное тестирование (Wikipedia)

### 1. Установка Android Studio
Скачайте и установите **Android Studio**.

В **SDK Manager** установите:
- Android SDK (версия **11.0 / API 30** или выше)
- Android SDK Platform-Tools
- Android SDK Build-Tools

---

### 2. Настройка переменных окружения (Windows)
Необходимо добавить путь к SDK в системные переменные, чтобы **Appium** видел эмулятор:

1. Создайте системную переменную:
   **ANDROID_HOME**
      ```
      C:\Users\Имя_Пользователя\AppData\Local\Android\Sdk
      ```

2. Добавьте в переменную **Path**:
   ```
   %ANDROID_HOME%\platform-tools
   %ANDROID_HOME%\tools
   ```

---

### 3. Настройка Appium
1. Установите **Node.js** с официального сайта.
2. Установите **Appium Server**:
   ```bash
   npm install -g appium
   ```
3. Установите драйвер **UiAutomator2**:
   ```bash
   appium driver install uiautomator2
   ```
4. Запустите сервер перед началом тестов:
   ```bash
   appium
   ```

---

### 4. Подготовка эмулятора и APK
- В **Android Studio → Device Manager** создайте и запустите эмулятор  
  (например, **Pixel 6, Android 13**).
- Скачайте `wikipedia-alpha.apk` и разместите его по пути, указанному в  
  `BaseTest.java` (например, `D:/wiki.apk` или в корне проекта).
- Ссылка на образ .apk https://disk.yandex.ru/d/LXVLAkkPl_kiaw

---

### 5. Запуск мобильных тестов
1. Убедитесь, что сервер **Appium** запущен и эмулятор активен.
2. Запустите тесты:
   ```bash
   mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml
   ```
Наглядная демонстрация запуска тестов:

https://github.com/user-attachments/assets/2ae1798f-9eb4-4b53-9feb-7de036e403d3



---

## 🧪 Реализованные сценарии

### SauceDemo (Web)
- **Авторизация**: вход в систему с валидными данными
- **Корзина**: добавление товара и проверка его наличия в корзине
- **Сортировка**: изменение порядка товаров по цене
- **Оформление заказа**: прохождение всех этапов Checkout до экрана *"Thank you"*

### Wikipedia (Mobile)
- **Onboarding**: автоматический пропуск стартовых экранов
- **Поиск**: поиск статьи по запросу *"Java"*, проверка релевантности первого результата
- **Негативный тест**: проверка отображения пустого экрана при вводе бессмысленного запроса
- **Очистка**: проверка работы кнопки **"X"** (очистка поиска)
- **Навигация**: переход в раздел **Saved** через нижний Tab Bar
