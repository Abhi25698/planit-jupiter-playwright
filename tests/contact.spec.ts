import { test, expect } from '@playwright/test';
import { HomePage } from '../pages/HomePage';
import { ContactPage } from '../pages/ContactPage';
import { validContact } from '../test-data/contact';

test.describe('Contact page', () => {
  let contactPage: ContactPage;

  test.beforeEach(async ({ page }) => {
    const homePage = new HomePage(page);
    await homePage.open();
    await homePage.goToContact();
    await expect(page).toHaveURL(/#\/contact/);
    contactPage = new ContactPage(page);
  });

  test('TC01 - shows mandatory field errors and clears them once fields are filled', async () => {
    await contactPage.submit();

    await expect(contactPage.forenameError).toHaveText('Forename is required');
    await expect(contactPage.emailError).toHaveText('Email is required');
    await expect(contactPage.messageError).toHaveText('Message is required');

    await contactPage.fillMandatoryFields(validContact);

    await expect(contactPage.forenameError).toBeHidden();
    await expect(contactPage.emailError).toBeHidden();
    await expect(contactPage.messageError).toBeHidden();
  });

  for (let run = 1; run <= 5; run++) {
    test(`TC02 - submits feedback successfully (run ${run} of 5)`, async () => {
      await contactPage.fillMandatoryFields(validContact);
      await contactPage.submit();

      // The "Sending feedback" popup takes 4-21s, so this one check waits up to 30s
      await expect(contactPage.successMessage).toHaveText(
        `Thanks ${validContact.forename}, we appreciate your feedback.`,
        { timeout: 30_000 },
      );
    });
  }
});
