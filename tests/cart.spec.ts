import { test, expect } from '@playwright/test';
import { HomePage } from '../pages/HomePage';
import { ShopPage } from '../pages/ShopPage';
import { CartPage } from '../pages/CartPage';
import { cartItems } from '../test-data/cart';

test('TC03 - cart shows correct prices, subtotals and total', async ({ page }) => {
  const homePage = new HomePage(page);
  const shopPage = new ShopPage(page);
  const cartPage = new CartPage(page);
  const shopPrices = new Map<string, number>();

  await test.step('Buy items from the shop', async () => {
    await homePage.open();
    await homePage.goToShop();

    for (const item of cartItems) {
      shopPrices.set(item.name, await shopPage.getPrice(item.name));
      await shopPage.buy(item.name, item.quantity);
    }

    const totalQuantity = cartItems.reduce((sum, item) => sum + item.quantity, 0);
    await expect(shopPage.cartLink).toContainText(`Cart (${totalQuantity})`);
  });

  await test.step('Open the cart', async () => {
    await shopPage.goToCart();
    await expect(cartPage.rows).toHaveCount(cartItems.length);
  });

  let sumOfSubtotals = 0;

  await test.step('Verify price and subtotal for each product', async () => {
    for (const item of cartItems) {
      const row = await cartPage.getRow(item.name);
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
