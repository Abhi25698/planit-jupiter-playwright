# Jupiter Toys – Playwright + TypeScript UI Automation

![Playwright Tests](https://github.com/Abhi25698/planit-jupiter-playwright/actions/workflows/playwright.yml/badge.svg)

Automated UI tests for the [Jupiter Toys](https://jupiter.cloud.planittesting.com) demo app, built for the Planit technical assessment (Automation Test Engineer).

## Test cases

| ID | Test case | What is verified |
| --- | --- | --- |
| TC01 | Contact form validation | Submitting an empty form shows an error for Forename, Email and Message; the errors disappear once the fields are filled |
| TC02 | Successful contact submission | The success message "Thanks John, we appreciate your feedback." is shown. Runs **5 times** to prove a 100% pass rate |
| TC03 | Cart totals | After buying 2 Stuffed Frog, 5 Fluffy Bunny and 3 Valentine Bear: each cart price matches the shop price, each subtotal = price × quantity, and total = sum of subtotals |

## Tech stack

- [Playwright Test](https://playwright.dev) with TypeScript
- Browsers: Chromium, Firefox and WebKit
- CI: GitHub Actions
- Reporting: Playwright HTML report

## Project structure

```
├── .github/workflows/playwright.yml   # CI pipeline
├── pages/                             # Page Object Model
│   ├── BasePage.ts                    # shared top navigation
│   ├── HomePage.ts
│   ├── ContactPage.ts
│   ├── ShopPage.ts
│   └── CartPage.ts
├── test-data/                         # test inputs, kept out of the tests
│   ├── contact.ts
│   └── cart.ts
├── utils/
│   └── money.ts                       # converts "$10.99" to cents
├── tests/
│   ├── contact.spec.ts                # TC01, TC02 (x5)
│   └── cart.spec.ts                   # TC03
└── playwright.config.ts
```

## Getting started

**Prerequisites:** Node.js 18+ and Git.

```bash
git clone https://github.com/Abhi25698/planit-jupiter-playwright.git
cd planit-jupiter-playwright
npm ci
npx playwright install --with-deps
```

| Command | What it does |
| --- | --- |
| `npm test` | Run all tests on all three browsers |
| `npx playwright test --project=chromium` | Run on Chromium only |
| `npm run test:headed` | Run with a visible browser |
| `npm run test:ui` | Step through tests in Playwright UI mode |
| `npm run report` | Open the last HTML report |

To run against another environment: `BASE_URL=https://your-env.example.com npm test`

## Design decisions

- **Page Object Model:** each page is a class that owns its locators and actions. Pages extend `BasePage` to share the top navigation. Tests contain the scenario and assertions only.
- **No hard waits:** Playwright's auto-waiting and web-first assertions (`toHaveText`, `toBeHidden`) are used throughout. The contact form's "Sending feedback" popup takes a variable 4–21 seconds, so only that one assertion has a longer (30s) timeout.
- **Retries set to 0:** retries would hide flaky tests. Every pass is a first-attempt pass, which is what the 100% pass-rate requirement means.
- **TC02 runs 5 times as 5 named tests** ("run 1 of 5" … "run 5 of 5"), so each run is visible in the report and independent of the others.
- **Prices are read from the shop page, not hard-coded,** then compared with the cart.
- **Money is handled in cents** to avoid floating-point errors. The cart total is displayed differently from other amounts ("116.9" vs "$21.98"), so amounts are compared as numbers, not text.
- **Exact product name matching:** the shop has three "… Bear" products, so locators match the full name.
- **Stable locators:** element ids are used on the contact form because its labels aren't linked to the inputs. Navigation links are scoped to the top menu because the home page has a second "Shop" link.
- **Soft assertions in TC03** report every incorrect price or subtotal in one run, not just the first.

## Continuous integration

The GitHub Actions workflow runs on every push and pull request to `main`, and can be triggered manually from the Actions tab. It installs dependencies and browsers, runs the full suite, and uploads the HTML report as a build artifact. The same `npm test` command works in any CI tool, such as Jenkins.

## Results

Local run on 6 December 2026: **21 / 21 tests passed** (7 tests × 3 browsers), including 15 / 15 TC02 submissions.

## Possible improvements

- Negative contact cases (invalid email or telephone format)
- Cart quantity changes, item removal and checkout flow
- Accessibility checks with `@axe-core/playwright`
- ESLint and Prettier for consistent code style
- Playwright fixtures to create page objects automatically

## Author

Abhishek Kakulavarapu
