Status: Superseded by ADR-0013 (change request, 2026-12-18)

# Identity is chosen from a header selector, held in the session

A **User** picks who they are from a header selector listing the predefined **User**s. The chosen **User** is the **Current User**, kept in the session and changeable at any time. Browsing is free without a **Current User**, but booking and cancelling require one. A session-scoped header selector is the simplest surface that makes the scope of identity obvious and openly demonstrates that identity is not secure.

## Considered Options

- **Full-screen "who are you?" entry page.** Rejected: heavier than needed and hides who you currently are while browsing.
- **Fixed per browser, no switching.** Rejected: awkward to demo and to change identity, with no benefit.
- **Header selector, session-scoped (chosen).** Always visible, freely changeable, minimal.

## Consequences

- The **Current User** lives in the HTTP session.
- Booking and **Cancellation** must require a **Current User**; browsing must not.
- Attempting to book or cancel with no **Current User** is refused with a clear message asking to choose a **Current User**; no change is made.
