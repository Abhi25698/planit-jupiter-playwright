/Users/mohanavinash/.zshrc:2: command not found: Export
mohanavinash@Anons-MacBook planit-jupiter-playwright % git log --oneline
99ec9f3 (HEAD -> main, origin/main, origin/HEAD) Initial Playwright + TypeScript setup
mohanavinash@Anons-MacBook planit-jupiter-playwright % git status
On branch main
Your branch is up to date with 'origin/main'.

nothing to commit, working tree clean
mohanavinash@Anons-MacBook planit-jupiter-playwright % cat > playwright.config.ts << 'EOF'
heredoc> >....                                                                                                                                                   
  reporter: [['list'], ['html', { open: 'never' }]],

  use: {
    baseURL: process.env.BASE_URL ?? 'http://jupiter.cloud.planittesting.com',
    trace: 'retain-on-failure',
    screenshot: 'only-on-failure',
    video: 'retain-on-failure',
  },

  projects: [
    { name: 'chromium', use: { ...devices['Desktop Chrome'] } },
    { name: 'firefox', use: { ...devices['Desktop Firefox'] } },
    { name: 'webkit', use: { ...devices['Desktop Safari'] } },
  ],
});
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % npm pkg set scripts.test="playwright test"

mohanavinash@Anons-MacBook planit-jupiter-playwright % npm pkg set scripts.test:headed="playwright test --headed"

mohanavinash@Anons-MacBook planit-jupiter-playwright % npm pkg set scripts.test:ui="playwright test --ui"

mohanavinash@Anons-MacBook planit-jupiter-playwright % npm pkg set scripts.report="playwright show-report"
mohanavinash@Anons-MacBook planit-jupiter-playwright % npm pkg set description="Playwright + TypeScript UI automation for Jupiter Toys (Planit technical assessment)"

mohanavinash@Anons-MacBook planit-jupiter-playwright % npm pkg set author="Abhishek Kakulavarapu"

mohanavinash@Anons-MacBook planit-jupiter-playwright % npm pkg delete main
mohanavinash@Anons-MacBook planit-jupiter-playwright % git add .

mohanavinash@Anons-MacBook planit-jupiter-playwright % git commit -m "Configure baseURL, timeouts, reporters, browsers and npm scripts"

[main c7fc9a2] Configure baseURL, timeouts, reporters, browsers and npm scripts
 2 files changed, 21 insertions(+), 71 deletions(-)
mohanavinash@Anons-MacBook planit-jupiter-playwright % git push
Enumerating objects: 7, done.
Counting objects: 100% (7/7), done.
Delta compression using up to 8 threads
Compressing objects: 100% (4/4), done.
Writing objects: 100% (4/4), 1013 bytes | 1013.00 KiB/s, done.
Total 4 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (1/1), completed with 1 local object.
To https://github.com/Abhi25698/planit-jupiter-playwright.git
   99ec9f3..c7fc9a2  main -> main
mohanavinash@Anons-MacBook planit-jupiter-playwright % sed -i '' 's#http://jupiter#https://jupiter#' playwright.config.ts
mohanavinash@Anons-MacBook planit-jupiter-playwright % mkdir -p pages test-data
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     
    await this.homeLink.click();
  }

  async goToShop() {
    await this.shopLink.click();
  }

  async goToContact() {
    await this.contactLink.click();
  }

  async goToCart() {
    await this.cartLink.click();
  }
}
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % cat > pages/HomePage.ts << 'EOF'
import { Page } from '@playwright/test';
import { BasePage } from './BasePage';

export class HomePage extends BasePage {
  constructor(page: Page) {
    super(page);
  }

  async open() {
    await this.page.goto('/#/home');
  }
}
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     
    this.emailError = page.locator('#email-err');
    this.messageError = page.locator('#message-err');
    this.successMessage = page.locator('.alert-success');
  }

  async submit() {
    await this.submitButton.click();
  }

  async fillMandatoryFields(details: ContactDetails) {
    await this.forenameInput.fill(details.forename);
    await this.emailInput.fill(details.email);
    await this.messageInput.fill(details.message);
  }
}
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % cat > test-data/contact.ts << 'EOF'
import { ContactDetails } from '../pages/ContactPage';

export const validContact: ContactDetails = {
  forename: 'John',
  email: 'john.example@planit.net.au',
  message: 'Great toys, thank you!',
};
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % git add .

mohanavinash@Anons-MacBook planit-jupiter-playwright % git commit -m "Add BasePage, HomePage and ContactPage page objects with contact test data"

[main 53e00a8] Add BasePage, HomePage and ContactPage page objects with contact test data
 5 files changed, 97 insertions(+), 1 deletion(-)
 create mode 100644 pages/BasePage.ts
 create mode 100644 pages/ContactPage.ts
 create mode 100644 pages/HomePage.ts
 create mode 100644 test-data/contact.ts
mohanavinash@Anons-MacBook planit-jupiter-playwright % git push
Enumerating objects: 11, done.
Counting objects: 100% (11/11), done.
Delta compression using up to 8 threads
Compressing objects: 100% (8/8), done.
Writing objects: 100% (9/9), 1.62 KiB | 1.63 MiB/s, done.
Total 9 (delta 2), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (2/2), completed with 2 local objects.
To https://github.com/Abhi25698/planit-jupiter-playwright.git
   c7fc9a2..53e00a8  main -> main
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     
  });

  for (let run = 1; run <= 5; run++) {
    test(`TC02 - submits feedback successfully (run ${run} of 5)`, async () => {
      await contactPage.fillMandatoryFields(validContact);
      await contactPage.submit();

      // The "Sending feedback" popup takes ~10s, so this one check waits up to 30s
      await expect(contactPage.successMessage).toHaveText(
        `Thanks ${validContact.forename}, we appreciate your feedback.`,
        { timeout: 30_000 },
      );
    });
  }
});
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright test tests/contact.spec.ts --project=chromium

Running 6 tests using 4 workers

  ✓  1 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (18.1s)
  ✓  2 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (4.6s)
  ✓  3 [chromium] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (3.2s)
  ✓  4 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (7.1s)
  ✓  5 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (13.6s)
  ✓  6 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (13.1s)

  6 passed (18.9s)

To open last HTML report run:

  npx playwright show-report

mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright show-report

  Serving HTML report at http://localhost:9323. Press Ctrl+C to quit.
^C
mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright test tests/contact.spec.ts

Running 18 tests using 4 workers

  ✓   1 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (14.6s)
  ✓   2 [chromium] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (2.8s)
  ✓   3 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (18.7s)
  ✓   4 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (9.1s)
  ✓   5 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (10.5s)
  ✓   6 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (13.1s)
  ✓   7 [firefox] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (3.1s)
  ✓   8 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (8.4s)
  ✓   9 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (4.3s)
  ✓  10 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (4.3s)
  ✓  11 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (7.3s)
  ✓  12 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (9.4s)
  ✓  13 [webkit] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (5.0s)
  ✓  14 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (6.8s)
  ✓  15 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (9.5s)
  ✓  16 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (5.1s)
  ✓  17 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (5.3s)
  ✓  18 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (4.1s)

  18 passed (39.7s)

To open last HTML report run:

  npx playwright show-report

mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright show-report

  Serving HTML report at http://localhost:9323. Press Ctrl+C to quit.
^C
mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright test tests/contact.spec.ts --project=chromium --headed

Running 6 tests using 4 workers

  ✓  1 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (7.4s)
  ✓  2 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (8.0s)
  ✓  3 [chromium] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (7.1s)
  ✓  4 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (10.9s)
  ✓  5 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (4.4s)
  ✓  6 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (4.3s)

  6 passed (15.2s)

To open last HTML report run:

  npx playwright show-report

mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright show-report

  Serving HTML report at http://localhost:9323. Press Ctrl+C to quit.
^C
mohanavinash@Anons-MacBook planit-jupiter-playwright % git add .

mohanavinash@Anons-MacBook planit-jupiter-playwright % git commit -m "Add contact page tests: TC01 validation and TC02 submission x5"

[main cd52a21] Add contact page tests: TC01 validation and TC02 submission x5
 1 file changed, 43 insertions(+)
 create mode 100644 tests/contact.spec.ts
mohanavinash@Anons-MacBook planit-jupiter-playwright % git push
Enumerating objects: 5, done.
Counting objects: 100% (5/5), done.
Delta compression using up to 8 threads
Compressing objects: 100% (3/3), done.
Writing objects: 100% (4/4), 956 bytes | 956.00 KiB/s, done.
Total 4 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (1/1), completed with 1 local object.
To https://github.com/Abhi25698/planit-jupiter-playwright.git
   53e00a8..cd52a21  main -> main
mohanavinash@Anons-MacBook planit-jupiter-playwright % mkdir -p utils
mohanavinash@Anons-MacBook planit-jupiter-playwright % cat > utils/money.ts << 'EOF'
/**
 * Converts money text such as "$10.99" or "Total: 116.9" into whole cents (1099, 11690).
 * Working in cents avoids floating-point errors, e.g. 0.1 + 0.2 = 0.30000000000000004.
 */
export function toCents(text: string): number {
  const numeric = text.replace(/[^0-9.]/g, '');
  if (!numeric) {
    throw new Error(`No amount found in "${text}"`);
  }
  return Math.round(parseFloat(numeric) * 100);
}
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     
    });
  }

  async getPrice(name: string): Promise<number> {
    const priceText = await this.productCard(name).locator('.product-price').innerText();
    return toCents(priceText);
  }

  async buy(name: string, quantity: number) {
    const buyButton = this.productCard(name).getByRole('link', { name: 'Buy' });
    for (let i = 0; i < quantity; i++) {
      await buyButton.click();
    }
  }
}
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     

  async getRow(name: string): Promise<CartRow> {
    const cells = this.row(name).locator('td');
    return {
      price: toCents(await cells.nth(1).innerText()),
      // Quantity is an input box, so read its value rather than its text
      quantity: Number(await cells.nth(2).locator('input').inputValue()),
      subtotal: toCents(await cells.nth(3).innerText()),
    };
  }

  async getTotal(): Promise<number> {
    return toCents(await this.total.innerText());
  }
}
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % cat > test-data/cart.ts << 'EOF'
export type CartItem = {
  name: string;
  quantity: number;
};

export const cartItems: CartItem[] = [
  { name: 'Stuffed Frog', quantity: 2 },
  { name: 'Fluffy Bunny', quantity: 5 },
  { name: 'Valentine Bear', quantity: 3 },
];
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     
      const expectedPrice = shopPrices.get(item.name)!;

      // Soft assertions: report every wrong value, not just the first one
      expect.soft(row.quantity, `${item.name} quantity`).toBe(item.quantity);
      expect.soft(row.price, `${item.name} price matches shop`).toBe(expectedPrice);
      expect.soft(row.subtotal, `${item.name} subtotal`).toBe(expectedPrice * item.quantity);

      sumOfSubtotals += row.subtotal;
    }
  });

  await test.step('Verify total equals the sum of subtotals', async () => {
    expect(await cartPage.getTotal(), 'cart total').toBe(sumOfSubtotals);
  });
});
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright test tests/cart.spec.ts --project=chromium


Running 1 test using 1 worker

  ✓  1 [chromium] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (3.2s)

  1 passed (3.8s)

To open last HTML report run:

  npx playwright show-report

mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright show-report

  Serving HTML report at http://localhost:9323. Press Ctrl+C to quit.
^C
mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright test

Running 21 tests using 4 workers

  ✓   1 [chromium] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (2.7s)
  ✓   2 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (10.4s)
  ✓   3 [chromium] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (3.4s)
  ✓   4 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (18.4s)
  ✓   5 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (4.2s)
  ✓   6 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (5.0s)
  ✓   7 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (7.2s)
  ✓   8 [firefox] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (3.8s)
  ✓   9 [firefox] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (2.8s)
  ✓  10 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (5.3s)
  ✓  11 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (3.9s)
  ✓  12 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (7.4s)
  ✓  13 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (4.8s)
  ✓  14 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (17.1s)
  ✓  15 [webkit] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (4.4s)
  ✓  16 [webkit] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (3.2s)
  ✓  17 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (6.0s)
  ✓  18 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (20.9s)
  ✓  19 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (5.5s)
  ✓  20 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (6.5s)
  ✓  21 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (15.5s)

  21 passed (47.4s)

To open last HTML report run:

  npx playwright show-report

mohanavinash@Anons-MacBook planit-jupiter-playwright % git add .

mohanavinash@Anons-MacBook planit-jupiter-playwright % git commit -m "Add Shop and Cart page objects, money helper and TC03 cart totals test"

[main fe6a9a3] Add Shop and Cart page objects, money helper and TC03 cart totals test
 5 files changed, 143 insertions(+)
 create mode 100644 pages/CartPage.ts
 create mode 100644 pages/ShopPage.ts
 create mode 100644 test-data/cart.ts
 create mode 100644 tests/cart.spec.ts
 create mode 100644 utils/money.ts
mohanavinash@Anons-MacBook planit-jupiter-playwright % git push
Enumerating objects: 15, done.
Counting objects: 100% (15/15), done.
Delta compression using up to 8 threads
Compressing objects: 100% (10/10), done.
Writing objects: 100% (11/11), 2.85 KiB | 2.85 MiB/s, done.
Total 11 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (1/1), completed with 1 local object.
To https://github.com/Abhi25698/planit-jupiter-playwright.git
   cd52a21..fe6a9a3  main -> main
mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright test

Running 21 tests using 4 workers

  ✓   1 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (15.4s)
  ✓   2 [chromium] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (3.5s)
  ✓   3 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (15.2s)
  ✓   4 [chromium] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (2.9s)
  ✓   5 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (5.1s)
  ✓   6 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (8.0s)
  ✓   7 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (8.7s)
  ✓   8 [firefox] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (4.1s)
  ✓   9 [firefox] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (3.1s)
  ✓  10 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (13.7s)
  ✓  11 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (6.1s)
  ✓  12 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (9.2s)
  ✓  13 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (5.4s)
  ✓  14 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (3.8s)
  ✓  15 [webkit] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (3.9s)
  ✓  16 [webkit] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (2.7s)
  ✓  17 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (4.4s)
  ✓  18 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (6.1s)
  ✓  19 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (8.4s)
  ✓  20 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (6.5s)
  ✓  21 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (7.6s)

  21 passed (40.0s)

To open last HTML report run:

  npx playwright show-report

mohanavinash@Anons-MacBook planit-jupiter-playwright % npx playwright show-report

  Serving HTML report at http://localhost:9323. Press Ctrl+C to quit.
^C
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     
    - uses: actions/setup-node@v4
      with:
        node-version: lts/*
    - name: Install dependencies
      run: npm ci
    - name: Install Playwright Browsers
      run: npx playwright install --with-deps
    - name: Run Playwright tests
      run: npm test
    - uses: actions/upload-artifact@v4
      if: ${{ !cancelled() }}
      with:
        name: playwright-report
        path: playwright-report/
        retention-days: 30
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     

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
heredoc> 
mohanavinash@Anons-MacBook planit-jupiter-playwright % >....                                                                                                     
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
EOF
mohanavinash@Anons-MacBook planit-jupiter-playwright % npm test


> planit-jupiter-playwright@1.0.0 test
> playwright test


Running 21 tests using 4 workers

  ✓   1 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (7.1s)
  ✓   2 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (8.1s)
  ✓   3 [chromium] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (3.5s)
  ✓   4 [chromium] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (2.8s)
  ✓   5 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (9.2s)
  ✓   6 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (14.5s)
  ✓   7 [chromium] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (4.2s)
  ✓   8 [firefox] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (4.0s)
  ✓   9 [firefox] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (3.0s)
  ✓  10 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (17.1s)
  ✓  11 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (5.0s)
  ✓  12 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (10.0s)
  ✓  13 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (16.6s)
  ✓  14 [firefox] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (18.5s)
  ✓  15 [webkit] › tests/cart.spec.ts:7:1 › TC03 - cart shows correct prices, subtotals and total (4.2s)
  ✓  16 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 1 of 5) (13.2s)
  ✓  17 [webkit] › tests/contact.spec.ts:17:3 › Contact page › TC01 - shows mandatory field errors and clears them once fields are filled (2.9s)
  ✓  18 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 2 of 5) (5.9s)
  ✓  19 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 3 of 5) (13.8s)
  ✓  20 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 4 of 5) (15.9s)
  ✓  21 [webkit] › tests/contact.spec.ts:32:5 › Contact page › TC02 - submits feedback successfully (run 5 of 5) (4.3s)

  21 passed (54.3s)

To open last HTML report run:

  npx playwright show-report

mohanavinash@Anons-MacBook planit-jupiter-playwright % 