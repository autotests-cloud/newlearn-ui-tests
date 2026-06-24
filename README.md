# gradle-junit5-selenide

Эталон: **gradle** + **junit5** + **selenide**

```
src/test/java/guru/qa/
  pages/   — BasePage, LoginPage
  tests/   — LoginTest
```

```bash
./gradlew test -Dbase.url=https://autotests-cloud.github.io/newlearn-ui-tests
```

Selenoid ([selenoid.autotests.cloud](https://selenoid.autotests.cloud)):
```bash
./gradlew test \
  -Dbase.url=https://autotests-cloud.github.io/newlearn-ui-tests \
  -Dselenide.remote=https://user1:1234@selenoid.autotests.cloud/wd/hub
```

Демо-страница логина для тестов: `docs/login/` (GitHub Pages).
