# Warm, guided booking flow with Welcome-page identity

Supersedes ADR-0010. Also supersedes ADR-0005 and ADR-0012.

The 2026-12-18 change request replaces the header identity selector with a public **Welcome page** where a visitor chooses one predefined **User** from ADR-0001, becoming the **Current User** held in the session. All **Room** pages and book/cancel POSTs require that **Current User** and redirect to the **Welcome page** when it is absent; the **Welcome page**, `/css/**`, and error pages stay public, and choosing a **Current User** goes to the Rooms list. The header shows the **Current User**'s name and a "Change user" link back to the **Welcome page** (no dropdown). Booking now happens on its own page: the **Availability list** of free time ranges for one **Room** on a chosen date sits with the booking form and a click fills start/end. The catalogue uses warm beige/brown **Room** cards with no blue, and seed data is exactly 20 **Room**s (7 **Restricted Room**s, 13 normal), refined by the product owner from the client's "at least 10, several **Restricted Room**s". The Rooms list offers a Type filter (`All` / `Normal` / `Restricted`), a case-insensitive name search, and sorting by name or capacity, all as plain GET query parameters, and shows a Rooms count and a "No Rooms match" message when nothing matches.

## Considered Options

- **Keep browsing free and refuse only on booking/cancelling (ADR-0010).** Rejected: the client asked that Rooms pages no longer fail without a chosen **User**, so every Rooms page now redirects to the **Welcome page**.
- **Header selector, changeable at any time (ADR-0010).** Rejected: the client wants a separate Welcome page and no dropdown in the top bar.
- **Availability via the filtered room list and hourly grid (ADR-0005, ADR-0012).** Rejected: the client wants the availability list and booking form together on the Booking page.
- **Pagination for the Rooms list.** Rejected: 20 Rooms fit on one page.
- **Warm beige/brown cards and exactly 20 seeded Rooms (chosen).** The client's "at least 10, several restricted" was refined by the product owner to exactly 20 Rooms, 7 Restricted, keeping Hall A, Hall B and Lab 1 and adding 17 realistic campus rooms with capacities 8–200.

## Consequences

- Predefined identity without real authentication (ADR-0001) remains unchanged; the **Current User** is chosen once on the **Welcome page** and is not switchable from the header.
- Booking validation (ADR-0008, ADR-0011), cancellation rules (ADR-0004), and room locking (ADR-0003) remain unchanged.
- Seeding keeps at least 2 **Staff** and 2 **Student** users alongside the 20 **Room**s.
