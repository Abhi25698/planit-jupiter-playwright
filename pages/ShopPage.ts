import { Page, Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { toCents } from '../utils/money';

export class ShopPage extends BasePage {
  readonly products: Locator;

  constructor(page: Page) {
    super(page);
    this.products = page.locator('li.product');
  }

  // Exact name match: "Valentine Bear" must not also match "Teddy Bear" or "Smiley Bear"
  productCard(name: string): Locator {
    return this.products.filter({
      has: this.page.getByRole('heading', { name, exact: true }),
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
