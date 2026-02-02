# Automation task (Java + Selenium + JUnit)

## Tech stack / dependencies

- Java 21
- Selenium WebDriver (JARs are in `lib/`)
- JUnit (standalone JAR is in `lib/`)
- Chrome browser (tests use `ChromeDriver`)

## Test output

After each test results are written to:

`testResults/test_<testMethodName>_<timestamp>.txt`

The same output is also printed to the console.

## Notes about coordinate clicking

The coordinate-based test relies on:
- screen: **1920x1080**
- scaling: **100%**
