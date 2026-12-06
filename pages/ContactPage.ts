import { Page, Locator } from '@playwright/test';
import { BasePage } from './BasePage';

export type ContactDetails = {
  forename: string;
  email: string;
  message: string;
};

export class ContactPage extends BasePage {
  readonly forenameInput: Locator;
  readonly emailInput: Locator;
  readonly messageInput: Locator;
  readonly submitButton: Locator;
  readonly forenameError: Locator;
  readonly emailError: Locator;
  readonly messageError: Locator;
  readonly successMessage: Locator;

  constructor(page: Page) {
    super(page);
    // Ids used because the form labels are not linked to their inputs
    this.forenameInput = page.locator('#forename');
    this.emailInput = page.locator('#email');
    this.messageInput = page.locator('#message');
    this.submitButton = page.getByRole('link', { name: 'Submit' });
    this.forenameError = page.locator('#forename-err');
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
