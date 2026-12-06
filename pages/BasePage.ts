import { Page, Locator } from '@playwright/test';

export class BasePage {
  readonly page: Page;
  readonly homeLink: Locator;
  readonly shopLink: Locator;
  readonly contactLink: Locator;
  readonly cartLink: Locator;

  constructor(page: Page) {
    this.page = page;
    // Scoped to the top menu: the home page has a second "Shop" link
    const navbar = page.locator('.navbar');
    this.homeLink = navbar.locator('a[href="#/home"]');
    this.shopLink = navbar.locator('a[href="#/shop"]');
    this.contactLink = navbar.locator('a[href="#/contact"]');
    this.cartLink = navbar.locator('a[href="#/cart"]');
  }

  async goToHome() {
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
