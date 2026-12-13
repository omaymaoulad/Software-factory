# Identity via predefined user selector, no real authentication

The app needs to know *who* books a **Room** so that "who has the room" is visible and so that **Restricted Room**s can be limited. Real authentication is explicitly out of scope for this project's guide. We decided to identify the **User** with a simple selector over a fixed set of predefined **User**s, each with exactly one **Role** (`Student` or `Staff`); only `Staff` may book a **Restricted Room**. This is intentionally insecure: a **User** can pick any identity and claim the `Staff` **Role**. We accept that trade-off for simplicity.

## Considered Options

- **Email + password login (Spring Security).** Rejected: real authentication is out of scope, it adds a user store, password handling, login/logout and CSRF concerns, and contradicts the "easy to use" goal.
- **Free-text booker name, no identity.** Rejected: with no identity there is no reliable way to enforce that only `Staff` book a **Restricted Room**, and "who has the room" becomes unreliable.
- **Predefined user selector (chosen).** Enough identity to attribute **Booking**s and to gate **Restricted Room**s, with none of the cost of authentication.

## Consequences

- Access control is symbolic, not a security boundary. Anyone can act as any predefined **User**.
- The predefined **User**s and their **Role**s must be seeded with the app.
- Changing to real authentication later means replacing the selector with a login and treating the chosen **User** as a session identity.
