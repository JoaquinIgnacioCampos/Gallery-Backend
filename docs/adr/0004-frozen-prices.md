# 4. Frozen prices and derived discounts

Status: accepted

## Context
Prices and discounts change over time, but an invoice must keep showing what the customer paid.

## Decision
- The effective price is computed, not stored: `PrecioVigente` applies a discount only if it has a percentage and an
  end date that has not passed. The cart and the checkout both call it, so what is shown is what is charged.
- At checkout the amounts are copied into `ItemFactura` (total and discount). Later changes to the variant do not
  touch past invoices.
- A commission's price is agreed with the client before payment, and the client's acceptance must carry the same
  amount.

## Consequences
- An expired discount stops applying by itself; no job has to clear it.
- Historical invoices are immutable in practice.
- A discount without an end date never applies, which avoids accidental permanent discounts.
