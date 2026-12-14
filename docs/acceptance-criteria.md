# Acceptance Criteria

Behaviour the finished app must satisfy. Each criterion should become at least one test.

## Seed data

- Seeding runs only when the database is empty.
- Predefined **User**s: `Alice` (`Student`), `Bob` (`Student`), `Carol` (`Staff`).
- **Room**s: `Hall A` (`capacity` 30, not restricted), `Hall B` (`capacity` 20, not restricted), `Lab 1` (`capacity` 16, **restricted**).

## Identity

- A header selector lists the predefined **User**s and shows the **Current User**.
- The **Current User** persists in the session and can be changed at any time.
- Browsing works without a **Current User**; booking and **Cancellation** require one.
- Attempting to book or cancel with no **Current User** is refused with a clear message asking to choose a **Current User**; no change is made.

## Room

- Every **Room** has a unique `name`, a `capacity`, and a `restricted` flag.
- A **Room**'s `capacity` is displayed but no **Booking** rule depends on it.

## Booking

- A **User** can book an available **Room** for a single date over a half-open `[startTime, endTime)`.
- Back-to-back **Booking**s on the same **Room** and date are allowed; overlapping ones are rejected.
- When a **Booking** is rejected because the **Room** is not available on that slot (overlap or concurrent conflict), the app shows a clear message stating the **Room** is not available on that slot.
- **Two simultaneous overlapping **Booking** attempts for the same **Room** produce exactly one **Booking** and one conflict** (requires a test with two concurrent bookings).
- After a successful **Booking**, the app shows a clear confirmation message and the **Booking** is visible on the **Room**'s page.

## Availability

- With no filter, the room list shows every **Room**.
- Given a `date` and a complete, valid `[start, end)` window, the list shows only **Available Room**s.
- When a valid filter yields no **Available Room**, the app shows a clear message that no room is available (not just an empty list).
- Partial or invalid filter input applies no filter and shows every **Room**.

## Visibility

- A **Room**'s page lists its **Booking**s, each showing only the owning **User**'s name, visible to every **User**.
- A **Room**'s page lists only **Booking**s that have not ended (`endTime` ≥ now), sorted by `date` then `startTime`; fully past **Booking**s are hidden.

## Booking validation

- Every **Booking** field is required.
- `startTime` must be strictly before `endTime`; otherwise the **Booking** is rejected with a clear message.
- A **Booking** whose start (`date` + `startTime`) is already in the past is rejected with a clear message.
- A **Booking** may last at most 4 hours; longer ones are rejected with a clear message.
- A **Booking** must fall entirely within **Opening Hours** `08:00–18:00`; a start before `08:00` or an end after `18:00` is rejected with a clear message.
- A **Booking** `date` may be at most 14 days ahead (never in the past); later dates are rejected with a clear message.
- There is no limit on the number of **Booking**s per **User**.

## Cancellation

- The owning **User** can cancel their **Booking** while the current time is strictly before its `startTime`.
- A **User** cannot cancel another **User**'s **Booking**.
- A **User** cannot cancel a **Booking** once its `startTime` has been reached.
- When a **Cancellation** is refused (not the owner, or `startTime` already reached), the app shows a clear message explaining the reason and makes no change.
- After a successful **Cancellation**, the app shows a clear confirmation message and the **Booking** disappears from the **Room**'s page.
- After a **Booking** is cancelled, the same **Room** and time window can be booked again immediately.
- A cancelled **Booking** appears on no page and does not occupy its **Room**; its row is retained with status `CANCELLED`.

## Restricted Room

- A `Student` cannot book a **Restricted Room**.
- A `Staff` **User** can book a **Restricted Room**.
- When a `Student` attempts to book a **Restricted Room**, the app refuses with a clear message stating that only **Staff** may book a **Restricted Room**; no **Booking** is created.
