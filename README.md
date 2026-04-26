# 🏦 Parabank BDD Automation Framework

A production-grade **BDD Test Automation Framework** for the [Parabank](https://parabank.parasoft.com) banking application built with:

- ☕ **Java 17**
- 🌐 **Selenium WebDriver 4.18**
- 🥒 **Cucumber BDD 7.15**
- 🧪 **TestNG 7.9**
- ⚙️ **Maven**
- 📊 **Extent Reports 5**

---

## 📁 Project Structure

```
ParabankBDDFramework/
├── src/
│   ├── main/java/com/parabank/
│   │   ├── pages/                   ← Page Object Model classes
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── HomePage.java
│   │   │   ├── RegisterPage.java
│   │   │   ├── OpenAccountPage.java
│   │   │   ├── TransferFundsPage.java
│   │   │   ├── BillPayPage.java
│   │   │   ├── LoanPage.java
│   │   │   └── TransactionPage.java
│   │   └── utils/                   ← Utility classes
│   │       ├── ConfigReader.java
│   │       ├── DriverManager.java
│   │       ├── ScreenshotUtil.java
│   │       └── WaitUtil.java
│   └── test/
│       ├── java/com/parabank/
│       │   ├── hooks/
│       │   │   └── Hooks.java       ← Before/After hooks
│       │   ├── runners/
│       │   │   ├── TestRunner.java       ← Full regression runner
│       │   │   └── SmokeTestRunner.java  ← Smoke test runner
│       │   └── stepdefs/
│       │       ├── LoginSteps.java
│       │       ├── RegisterSteps.java
│       │       └── CommonSteps.java
│       └── resources/
│           ├── features/            ← Gherkin feature files
│           │   ├── login.feature
│           │   ├── register.feature
│           │   ├── open_account.feature
│           │   ├── transfer_funds.feature
│           │   ├── bill_payment.feature
│           │   ├── loan_request.feature
│           │   └── find_transactions.feature
│           ├── extent.properties    ← Extent Reports config
│           ├── cucumber.properties
│           └── log4j2.xml
├── config/
│   └── config.properties            ← App config (URL, browser, waits)
├── reports/                         ← Generated test reports
├── screenshots/                     ← Failure screenshots
├── testng.xml
└── pom.xml
```

---

## ⚙️ Prerequisites

| Tool | Version |
|---|---|
| Java JDK | 17+ |
| Maven | 3.8+ |
| Eclipse IDE | 2023+ (with TestNG plugin) |
| Chrome / Firefox / Edge | Latest |

---

## 🚀 How to Set Up in Eclipse

1. **Clone or extract** the project into your workspace
2. Open Eclipse → `File` → `Import` → `Existing Maven Projects`
3. Browse to `ParabankBDDFramework` folder and click Finish
4. Right-click project → `Maven` → `Update Project` → OK
5. Wait for all dependencies to download

---

## ▶️ How to Run Tests

### Option 1 — Run via TestNG XML (Recommended)
Right-click `testng.xml` → `Run As` → `TestNG Suite`

### Option 2 — Run via Maven (Command Line)
```bash
# Run full regression suite
mvn clean test

# Run only Smoke tests
mvn clean test -Dcucumber.filter.tags="@Smoke"

# Run only Login tests
mvn clean test -Dcucumber.filter.tags="@Login"

# Run specific module
mvn clean test -Dcucumber.filter.tags="@TransferFunds"

# Run with specific browser
mvn clean test -Dbrowser=firefox

# Run headless
mvn clean test -Dheadless=true
```

### Option 3 — Run Feature File Directly
Right-click any `.feature` file → `Run As` → `Cucumber Feature`

---

## 🏷️ Available Tags

| Tag | Description |
|---|---|
| `@Smoke` | Critical path tests — run on every build |
| `@Regression` | Full regression suite |
| `@Login` | Login module tests |
| `@Register` | Registration module tests |
| `@OpenAccount` | Open New Account tests |
| `@TransferFunds` | Fund Transfer tests |
| `@BillPay` | Bill Payment tests |
| `@LoanRequest` | Loan Request tests |
| `@Transactions` | Find Transactions tests |
| `@ValidLogin` | Valid login scenario |
| `@InvalidLogin` | Invalid credentials scenarios |
| `@Logout` | Logout scenario |

---

## 🌐 Browser Configuration

Edit `config/config.properties` to switch browser:

```properties
# Options: chrome | firefox | edge
browser=chrome

# Run headless (no UI)
headless=false
```

Or pass via Maven:
```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=chrome -Dheadless=true
```

---

## 📊 Test Reports

After execution, reports are generated at:

| Report | Location |
|---|---|
| **Extent Spark Report** | `reports/SparkReport/SparkReport.html` |
| **Cucumber HTML Report** | `reports/cucumber-reports/cucumber-html-report.html` |
| **Cucumber JSON** | `reports/cucumber-reports/cucumber.json` |
| **Log File** | `reports/logs/parabank-automation.log` |
| **Screenshots** | `screenshots/` |

Open `SparkReport.html` in a browser for the best visual report.

---

## 🧪 Test Modules & Scenarios

### 1. Login Module (`login.feature`)
- ✅ Successful login with valid credentials
- ❌ Login with invalid username
- ❌ Login with invalid password
- ❌ Login with both invalid credentials
- ❌ Login with empty fields
- 🔓 Logout after login

### 2. Registration Module (`register.feature`)
- ✅ Successful registration with valid details
- ❌ Registration with all empty fields (validation errors)
- ❌ Registration with duplicate username
- ❌ Registration with mismatched passwords

### 3. Open New Account (`open_account.feature`)
- ✅ Open SAVINGS account
- ✅ Open CHECKING account
- ✅ Open multiple account types (Scenario Outline)

### 4. Transfer Funds (`transfer_funds.feature`)
- ✅ Transfer valid amount between accounts
- ✅ Transfer large amount
- ❌ Transfer zero amount
- ❌ Transfer invalid amounts (Scenario Outline)

### 5. Bill Payment (`bill_payment.feature`)
- ✅ Pay bill with valid payee details
- ❌ Submit without payee name
- ✅ Pay multiple payees (Scenario Outline)

### 6. Loan Request (`loan_request.feature`)
- ✅ Apply for loan — Approved scenario
- ❌ Apply for loan — Denied scenario (too high amount)
- ✅ Multiple loan amounts (Scenario Outline)

### 7. Find Transactions (`find_transactions.feature`)
- 🔍 Search by amount
- 🔍 Search by date range
- 🔍 Search by transaction ID
- ✅ Page display verification

---

## 🔧 Framework Features

| Feature | Implementation |
|---|---|
| Page Object Model | ✅ All pages extend BasePage |
| BDD/Gherkin | ✅ All scenarios in .feature files |
| Data Driven Testing | ✅ Scenario Outline + Examples tables |
| Cross-Browser | ✅ Chrome, Firefox, Edge |
| Explicit Waits | ✅ WaitUtil with ExpectedConditions |
| Screenshot on Failure | ✅ Attached to Cucumber report |
| Extent Reports | ✅ SparkReport with pass/fail status |
| Logging | ✅ Log4j2 file + console logging |
| TestNG Integration | ✅ AbstractTestNGCucumberTests |
| Parallel Execution | ✅ Ready (set parallel=true in testng.xml) |
| Tags/Filtering | ✅ @Smoke, @Regression, module tags |
| Config Management | ✅ config.properties + ConfigReader |

---

## 💡 Troubleshooting

**ChromeDriver version mismatch?**
→ WebDriverManager auto-detects and downloads the correct driver. Ensure internet access.

**Tests failing on first run?**
→ Parabank demo sometimes resets. Re-run once.

**Import errors in Eclipse?**
→ Right-click project → Maven → Update Project → Force Update → OK

**"Element not found" errors?**
→ Increase `explicit.wait` in `config.properties`

---

## 👨‍💻 Author

**QA Automation Engineer**
Framework: Parabank BDD Selenium Automation
Stack: Java | Selenium | Cucumber BDD | TestNG | Maven | Extent Reports
