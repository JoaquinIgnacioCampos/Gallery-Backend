# 6. Commission payment and invoicing

Status: accepted

## Context
A commission (`Encargo`) is negotiated: the artist sets a price, the client accepts, the work is made, then paid. A
double click or a retry on "pay" must not create two invoices.

## Decision
- The states move through `PENDIENTE → APROBADO → EN_PROCESO → TERMINADO → PAGADO` (or `CANCELADO` while still
  pending); only the artist advances them, the client may cancel.
- The invoice and the purchase are issued on payment, not before, because nothing has been charged until then.
- `pagarEncargo` loads the commission with a pessimistic lock. A second concurrent payment waits, finds it already
  `PAGADO` and is rejected.

## Consequences
- One commission, at most one invoice, even under repeated requests.
- Payment itself is simulated by the frontend; the state change and invoice are real.
