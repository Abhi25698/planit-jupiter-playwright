import { Page, Locator } from '@playwright/test';
import { BasePage } from './BasePage';
import { toCents } from '../utils/money';

export type CartRow = {
  price: number;    // cents
  quantity: number;
  subtotal: number; // cents
};

export class CartPage extends BasePage {
  readonly rows: Locator;
  readonly total: Locator;

  constructor(page: Page) {
    super(page);
    this.rows = page.locator('tr.cart-item');
    this.total = page.locator('.total');
  }

  // Finds the row whose first cell (Item) is exactly this product name
  row(name: string): Locator {
    return this.rows.filter({
      has: this.page.locator('td:first-child', { hasText: new RegExp(`^\\s*${name}\\s*$`) }),
    });
  }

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
