# 3. Transactional checkout

Status: accepted

## Context
Paying turns a cart into a purchase that may include works from several artists. A failure halfway must not leave a
purchase without invoices, or stock removed without a sale. Two simultaneous checkouts of the same cart must not
charge it twice.

## Decision
`CheckoutServiceImpl.checkout` runs in one `@Transactional` method:
1. Lock the user's cart row (`PESSIMISTIC_WRITE`), so a second checkout waits and then finds the cart empty.
2. Validate every item (availability, quantity, stock across all lines of a variant) and collect every problem
   before writing anything.
3. Create one `Compra`, then one `Factura` per artist, with its `ItemFactura` lines.
4. Empty the cart.

## Consequences
- All or nothing: any exception rolls everything back.
- The client receives the full list of problematic items in a single 409 and can fix them at once.
- Checkouts of the same cart are serialized; different users do not block each other.
