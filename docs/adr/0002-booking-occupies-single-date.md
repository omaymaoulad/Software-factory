# A Booking occupies one Room on a single date

A **Booking** reserves one **Room** on exactly one date, from `startTime` to `endTime` as the half-open interval `[start, end)`. Back-to-back **Booking**s are allowed (`10:00–11:00` then `11:00–12:00` do not conflict). A **Booking** never spans multiple days or crosses midnight. This keeps overlap detection a simple same-date interval comparison and matches how a room is used on a campus.

## Considered Options

- **Date range (multi-day).** Rejected: a week-long **Booking** complicates overlap detection and availability, and nothing in the brief asks for it.
- **Fixed one-hour slots.** Rejected: it forces a slot grid the **User** did not ask for and cannot represent arbitrary `[start, end)` times.
- **Single date, half-open interval (chosen).** Simplest model that still prevents the double-booking the brief complains about.
