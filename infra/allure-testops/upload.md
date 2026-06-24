# Allure TestOps — переменные окружения для upload из CI

| Variable | Description |
|----------|-------------|
| `ALLURE_ENDPOINT` | URL TestOps, e.g. `https://testops.example.com` |
| `ALLURE_TOKEN` | API token (Jenkins credential / GitHub secret) |
| `ALLURE_PROJECT_ID` | Numeric project id |
| `ALLURE_LAUNCH_NAME` | Launch name, e.g. `ui-${BUILD_NUMBER}` |

## Jenkins

```groovy
withCredentials([string(credentialsId: 'allure-testops-token', variable: 'ALLURE_TOKEN')]) {
    sh '''
        allurectl upload \
          --endpoint $ALLURE_ENDPOINT \
          --token $ALLURE_TOKEN \
          --project-id $ALLURE_PROJECT_ID \
          --launch-name "jenkins-${BUILD_NUMBER}" \
          build/allure-results
    '''
}
```

## GitHub Actions

```yaml
- name: Upload to Allure TestOps
  env:
    ALLURE_ENDPOINT: ${{ secrets.ALLURE_ENDPOINT }}
    ALLURE_TOKEN: ${{ secrets.ALLURE_TOKEN }}
    ALLURE_PROJECT_ID: ${{ vars.ALLURE_PROJECT_ID }}
  run: |
    curl -sSL https://github.com/allure-framework/allurectl/releases/latest/download/allurectl_linux_amd64 -o allurectl
    chmod +x allurectl
    ./allurectl upload --endpoint "$ALLURE_ENDPOINT" --token "$ALLURE_TOKEN" \
      --project-id "$ALLURE_PROJECT_ID" --launch-name "gh-${GITHUB_RUN_ID}" allure-results
```
