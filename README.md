# Emotion UI Automated Tests

Maven-based UI test suite for Emotion/Nemesysco web applications using Selenide + JUnit 5 + Allure.

## Project Structure

- `automated-test/src/test/java/pages` page objects and reusable UI blocks
- `automated-test/src/test/java/specs` test scenarios
- `automated-test/src/test/java/utils` shared utility helpers
- `automated-test/src/main/resources` media/files used for upload and validation

## Prerequisites

- Java 8+
- Maven 3.8+
- Installed browser (default: Firefox)

## Quick Start

```bash
cd automated-test
mvn clean test
```

## Runtime Configuration

Tests can be configured via JVM properties (`-D...`) or environment variables.
JVM properties have priority over env vars.

| Purpose | JVM property | Environment variable | Default |
| --- | --- | --- | --- |
| Base URL | `test.baseUrl` | `TEST_BASE_URL` | `https://dev-org.nemesysco-api.com/login` |
| Browser | `test.browser` | `TEST_BROWSER` | `firefox` |
| Browser size | `test.browserSize` | `TEST_BROWSER_SIZE` | `1920x1080` |
| Headless mode | `test.headless` | `TEST_HEADLESS` | `false` |
| Timeout (ms) | `test.timeoutMs` | `TEST_TIMEOUT_MS` | `10000` |
| Page load timeout (ms) | `test.pageLoadTimeoutMs` | `TEST_PAGELOAD_TIMEOUT_MS` | `60000` |
| Login | `test.login` | `TEST_LOGIN` | empty (required) |
| Password | `test.password` | `TEST_PASSWORD` | empty (required) |

Example:

```bash
cd automated-test
mvn test \
  -Dtest.baseUrl=https://dev-admin.nemesysco-api.com/login \
  -Dtest.browser=chrome \
  -Dtest.headless=true \
  -Dtest.login=your.user@example.com \
  -Dtest.password=your-password
```

## Secrets

Sensitive values in `BaseConstant` no longer have real fallback values in code. Provide them via env variables or `-D` properties.

Start from:

```bash
cp automated-test/.env.example automated-test/.env.local
```

Examples of variables:

- `TEST_LOGIN`, `TEST_PASSWORD`
- `TEST_DEFAULT_USER_LOGIN`, `TEST_DEFAULT_USER_PASS`
- `TEST_ROLES_LOGIN`, `TEST_ROLES_PASS`
- `TEST_DOCKER_API_KEY`, `TEST_DOCKER_API_KEY_PASSWORD`
- `TEST_CARD_NUMBER`, `TEST_CARD_DATE`, `TEST_CARD_CVV`

Example via env:

```bash
set -a
source automated-test/.env.local
set +a

export TEST_LOGIN=your.user@example.com
export TEST_PASSWORD=your-password
export TEST_DOCKER_API_KEY=your-api-key
export TEST_DOCKER_API_KEY_PASSWORD=your-api-secret
```

## Allure Report

```bash
cd automated-test
mvn clean test
mvn allure:report
```

Generated report is in `automated-test/target/site/allure-maven-plugin`.
