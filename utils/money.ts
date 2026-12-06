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
