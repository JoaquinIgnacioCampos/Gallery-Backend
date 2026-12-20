# 5. Atomic stock decrement

Status: accepted

## Context
Two customers can buy the last unit at the same moment. Reading the stock and then writing it back in two steps would
let both succeed.

## Decision
Stock is decremented with a single conditional statement:
`UPDATE variante SET stock = stock - :n WHERE id = :id AND stock >= :n`. The number of affected rows says whether the
sale went through; zero raises `StockInsuficienteException` and the transaction rolls back.

## Consequences
- The database enforces the invariant, so no application-level locking is needed for stock.
- Combined with the cart lock from [ADR 3](0003-transactional-checkout.md), overselling is not possible.
- A lost race surfaces as a clear 409, not as negative stock.
