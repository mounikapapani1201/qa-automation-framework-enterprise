# QA Automation Framework - Enterprise

![Java](https://img.shields.io/badge/Java-11+-blue.svg)
![Selenium](https://img.shields.io/badge/Selenium-4.15.0-green.svg)
![TestNG](https://img.shields.io/badge/TestNG-7.8.1-orange.svg)

A production-grade Selenium WebDriver automation framework built with Java, TestNG, and best practices for enterprise-level QA testing.

## 🎯 Features

- ✅ **Page Object Model (POM)** - Clean, maintainable test structure
- ✅ **Parallel Execution** - Multi-threaded test runs (3 threads)
- ✅ **Cross-Browser Support** - Chrome, Firefox, Edge
- ✅ **Extent Reports** - Beautiful HTML test reports
- ✅ **CI/CD Integration** - GitHub Actions pipeline
- ✅ **Comprehensive Logging** - Log4j logging
- ✅ **WebDriverManager** - Automatic driver management

## 🏗️ Project Structure

```
qa-automation-framework-enterprise/
├── src/
│   ├── main/java/com/qa/automation/pages/
│   │   ├── BasePage.java
│   │   └── LoginPage.java
│   └── test/java/com/qa/automation/tests/
│       ├── BaseTest.java
│       └── LoginTests.java
├── src/test/resources/
│   └── config.properties
├── pom.xml
├── testng.xml
└── README.md
```

## 🚀 Quick Start

```bash
# Clone repository
git clone https://github.com/mounikapapani1201/qa-automation-framework-enterprise.git
cd qa-automation-framework-enterprise

# Install dependencies
mvn clean install

# Run tests
mvn clean test

# Run with specific browser
mvn clean test -Dbrowser=firefox

# Run specific test class
mvn test -Dtest=LoginTests
```

## 📊 Test Coverage

- Login Tests (5 scenarios)
- Page Object Model implementation
- Parallel execution support
- Extent Reports generation

## 🧪 Running Tests

```bash
# Run all tests
mvn clean test

# Run with parallel execution
mvn clean test -DparallelMode=methods -DthreadCount=3

# Run and generate report
mvn clean test && mvn surefire-report:report
```

## 📈 Test Reports

After execution, view reports at:
- **Extent Report**: `test-output/extent-report.html`
- **Surefire Report**: `target/surefire-reports/`

## 🛠️ Technologies

- Java 11+
- Selenium WebDriver 4.15
- TestNG 7.8
- Maven
- Extent Reports
- Log4j

## 📝 Configuration

Edit `src/test/resources/config.properties`:

```properties
app.url=https://demo.opencart.com
timeout=10
implicit.wait=5
explicit.wait=10
```

## 🎓 Best Practices

- Page Object Model pattern
- Fluent waits over hard sleeps
- Comprehensive logging
- Screenshot capture on failures
- Extent reporting
- CI/CD integration

## 📄 License

MIT License

## 👤 Author

Mounika Papani  
Senior QA Automation Engineer

---

**⭐ Star this repository if helpful!**
