# SauceDemo Web Automation Framework

A UI test automation framework for [SauceDemo](https://www.saucedemo.com), built with **Java, Selenium WebDriver, TestNG and Maven** using the **Page Object Model**. It covers login, inventory, cart, checkout and a full end-to-end purchase flow, with data-driven tests read from Excel.

## Tech Stack

| Area | Tool |
|------|------|
| Language | Java 11+ |
| UI automation | Selenium WebDriver 4.33 |
| Test framework | TestNG 7.10 |
| Build tool | Maven (Surefire plugin) |
| Test data | Apache POI 5.2 (Excel) |
| Config | `config.properties` |

## Key Features

- **Page Object Model**: one class per page, with a `BasePage` holding shared waits and helper methods.
- **Explicit waits only**: no implicit waits and no `Thread.sleep`, so tests are faster and more stable.
- **Data-driven testing**: login and checkout validation data is read from an Excel file through TestNG DataProviders.
- **Cross-browser support**: Chrome (default), Firefox and Edge, chosen from the config file.
- **Failure screenshots**: a TestNG listener saves a screenshot to `screenshots/` whenever a test fails.
- **Reusable base classes**: `BaseTest` handles driver setup and teardown, and `AuthenticatedBaseTest` handles login and checkout navigation helpers.
- **Test groups**: `Login`, `UserProfiles`, `Security`, `Inventory`, `ProductDetail`, `Menu`, `Footer`, `Cart`, `Checkout`, `EndToEnd`, `External` and `KnownIssue`.
- **Multiple user profiles**: standard, locked-out, problem, performance-glitch, error and visual users.
- **Negative and security checks**: invalid logins, direct access to protected pages without logging in, logout then Back button.
- **Window handling**: footer social links open in a new tab, which the framework switches to, checks and closes.
- **Config-driven**: browser, URL and credentials live in a properties file, not in the code.

## Test Coverage (52 test methods)

| Class | Covers |
|-------|--------|
| `LoginTest` | Page title, negative login (data-driven from Excel), positive login |
| `LoginEdgeCaseTest` | Empty username / password / both, wrong password, case-sensitive username, error close button |
| `UserProfileTest` | Locked-out user, problem / performance-glitch / error / visual users, login time check, duplicate-image behaviour of the problem user |
| `AccessControlTest` | Opening inventory, cart and checkout URLs without logging in, logout then Back button |
| `InventoryTest` | Sort A-Z / Z-A / price low-high / high-low, product count and names, unique images, add and remove items, cart badge, logout |
| `ProductDetailTest` | Detail page matches the list, add and remove from detail page, back to products |
| `MenuAndFooterTest` | Reset App State, All Items link, About link, footer social links (new tab handling) |
| `CartTest` | Item in cart, badge vs item count, remove item, continue shopping, price and total checks, all six products |
| `CheckoutStepOneTest` | Valid details, missing-field validation (data-driven), cancel back to cart |
| `CheckoutStepTwoTest` | Order overview details, single and multi-item totals with 8% tax |
| `CheckoutTest` | Order confirmation, cancel from overview, back home, cart emptied after an order |
| `EndToEndTest` | Login to inventory to cart to checkout to order confirmation |
| `KnownIssueTest` | Records that checkout can be reached with an empty cart (runs in its own `<test>`) |

## Project Structure

```
sauce_demo
├── pom.xml
├── testng.xml
├── screenshots/                  (created on first failure)
└── src/test
    ├── java
    │   ├── base           BaseTest, AuthenticatedBaseTest
    │   ├── dataprovider   TestDataProvider
    │   ├── listener       TestListener
    │   ├── pages          BasePage, LoginPage, InventoryPage, ProductDetailPage, CartPage,
    │   │                  CheckoutStepOnePage, CheckoutStepTwoPage, CheckoutCompletePage
    │   ├── tests          LoginTest, LoginEdgeCaseTest, UserProfileTest, AccessControlTest,
    │   │                  InventoryTest, ProductDetailTest, MenuAndFooterTest, CartTest,
    │   │                  CheckoutStepOneTest, CheckoutStepTwoTest, CheckoutTest,
    │   │                  EndToEndTest, KnownIssueTest
    │   └── utils          ConfigReader, ExcelReader
    └── resources
        ├── config.properties
        └── testdata.xlsx
```

## Prerequisites

- JDK 11 or higher
- Maven 3.6+
- Google Chrome (or Firefox / Edge)
- Internet access (the driver is downloaded automatically by Selenium Manager, built into Selenium 4.6+)

## Setup

1. Clone the repository
   ```bash
   git clone <your-repo-url>
   cd sauce_demo
   ```

2. Create `src/test/resources/config.properties`
   ```properties
   browser=chrome
   url=https://www.saucedemo.com
   username=standard_user
   password=secret_sauce
   ```
   `browser` can be `chrome`, `firefox` or `edge`. SauceDemo's login details are public and shown on the site's login page.

3. Add `src/test/resources/testdata.xlsx` with these sheets (first row is the header):

   | Sheet | Columns |
   |-------|---------|
   | `LoginData` | username, password, expectedError |
   | `PositiveTest` | username, password |
   | `CheckoutData` | firstName, lastName, postalCode, expectedError |

## Running the Tests

Run the full suite (uses `testng.xml`):
```bash
mvn clean test
```

To run a subset, edit `testng.xml`: remove classes from the `<classes>` list, or use the commented `<groups>` example in that file.

Tests in the `External` group (About link and footer social links) open third-party sites, so they depend on the internet and can be flaky. The `Known Issues` test runs in its own `<test>` block so it can be skipped easily.

## Reports and Screenshots

- TestNG and Surefire reports are generated in `target/surefire-reports/`.
- Screenshots of failed tests are saved in `screenshots/` as `<testName>_<timestamp>.png`.

## Design Notes

- **No implicit wait**: mixing implicit and explicit waits gives unpredictable timeouts, so every wait is explicit and lives in `BasePage`.
- **Actions that wait for their result**: `addToCart()` waits for the button to change to Remove, and `removeFromCart()` waits for it to disappear, so assertions on the cart badge don't race the page.
- **Locators by name, not position**: product prices are found by product name, so tests don't break if the sort order changes.
- **Setup in one place**: login and page creation happen in `AuthenticatedBaseTest`, so test classes only contain test logic.

## Possible Improvements

- Reporting with Extent Reports or Allure
- Parallel execution using `ThreadLocal<WebDriver>`
- CI pipeline (GitHub Actions or Jenkins)
- Headless mode and Docker / Selenium Grid execution
- Retry analyzer for flaky tests

## Author

**Your Name**
[LinkedIn](https://www.linkedin.com/in/nidhi-lad-622889268/) | [GitHub](https://github.com/NLAutoTech)
