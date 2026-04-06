# Insider Test Automation Framework

A Selenium + Java + TestNG test automation framework for Insider's website (insiderone.com).
Built with Page Object Model (POM) design pattern and cross-browser support.

## Prerequisites
- [Java JDK 21](https://www.oracle.com/java/technologies/downloads/)
- [Maven](https://maven.apache.org/download.cgi)
- Chrome and/or Firefox browser installed

## Test Scenarios
1. **Home Page Verification** - Visit insiderone.com, verify page loads with all main blocks
2. **Careers QA Jobs** - Navigate to Careers > See all teams > Quality Assurance, verify job listings
3. **Job Details Validation** - Verify Position, Department ("Quality Assurance"), Location ("Istanbul, Turkey")
4. **Apply Redirect** - Click Apply button, verify redirect to Lever application form

## How to Run

### Single browser (Chrome - default):
```bash
mvn clean test
```

### Cross-browser (Chrome + Firefox):
```bash
mvn clean test -Dsuite.all=src/test/resources/suites/crossBrowserSuite.xml
```

### Specific browser via parameter:
```bash
mvn clean test -DBROWSER=firefox
```

### Headless mode:
Set `HEADLESS = true` in `src/test/resources/config/config.properties`

## Project Structure
```
src/
  main/java/com/insider/
    pages/           - Page Object Model classes
    driver/          - WebDriver management (BrowserFactory, DriverManager)
    constants/       - Framework constants and config
    utils/           - Utility classes (BrowserUtils, LogUtils)
    helpers/         - Helper classes (screenshots, properties, files)
    report/          - ExtentReports and Allure report managers
    enums/           - Browser, Target, AuthorType, CategoryType
    exceptions/      - Custom exceptions
  test/java/com/insider/
    tests/           - Test classes
    common/          - BaseTest
    listeners/       - TestNG listeners (retry, reporting)
  test/resources/
    config/          - config.properties, allure config
    suites/          - TestNG suite XML files
```

## Reports
- **Extent Reports**: Generated in `reports/ExtentReports/`
- **Allure Reports**: Generated in `allure-results/`
- **Screenshots**: Captured on test failure in `ExportData/Images/`

## Cross-Browser Support
The framework supports parametric browser selection via TestNG XML suites:
- Chrome (default)
- Firefox
- Edge

Browser can be changed via:
- TestNG suite XML parameter
- `config.properties` BROWSER property
- Maven command line parameter
