# Booking constraints: 4h max, 08:00–18:00, 14 days ahead, no per-User cap

A **Booking** must respect four limits. It may last at most 4 hours. It must fall entirely inside **Opening Hours** of `08:00–18:00`, every day. Its `date` may be at most 14 days ahead of today (and never in the past, per ADR-0008). There is no limit on how many **Booking**s a single **User** may hold. Each rejection shows the **User** a clear message. These bounds keep rooms usable for their campus purpose, stop a single **Booking** from monopolising a **Room** for a whole day, and keep the horizon short enough that the schedule stays meaningful.

## Considered Options

- **No duration cap, or a longer cap.** Rejected: a 4-hour ceiling keeps slots reasonable and prevents all-day squatting.
- **No advance window, or a longer one (e.g. 30 days).** Rejected: 14 days balances planning ahead against keeping rooms open for near-term use.
- **24/7 opening hours.** Rejected: **Room**s are only usable during campus hours, so `08:00–18:00` is assumed.
- **A per-User Booking quota.** Rejected: nothing in the brief asks for fairness limits, so we explicitly allow unlimited **Booking**s per **User**.
- **The four limits above (chosen).**

## Consequences

- Validation must also reject: `startTime` before `08:00`, `endTime` after `18:00`, a duration over 4 hours, and a `date` more than 14 days ahead.
- "Today" and "now" are evaluated at booking time.
- `capacity` and per-**User** counts remain non-rules; `Availability` and conflict logic are unchanged.
