# gradle-junit5-selenide

Эталон: **gradle** + **junit5** + **selenide**

```
src/test/java/guru/qa/
  pages/   — BasePage, LoginPage
  tests/   — LoginTest
```

Тестируемое приложение: [one-page-form/login.html](https://qa-guru.github.io/one-page-form/login.html)

```bash
./gradlew test -Dbase.url=https://qa-guru.github.io/one-page-form
```

Selenoid ([selenoid.autotests.cloud](https://selenoid.autotests.cloud)):
```bash
./gradlew test \
  -Dbase.url=https://qa-guru.github.io/one-page-form \
  -Dselenide.remote=https://user1:1234@selenoid.autotests.cloud/wd/hub
```
