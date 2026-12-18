Status: Superseded by ADR-0013

# Availability is the room list filtered by date and window

A **User** sees what is free through the same room list used as a catalogue. With no filter, the list shows every **Room**. Given a `date` and a complete, valid `[start, end)` window, the list shows only **Available Room**s — **Room**s with no non-cancelled **Booking** overlapping that date and window. When a valid filter yields no **Available Room**, the app shows a clear "no room available" message (not just an empty list). Partial or invalid filter input applies no filter and shows every **Room**. This keeps a single page serving both browsing and availability search, and answers the brief's "see what's free" directly.

## Considered Options

- **Dedicated availability search page.** Rejected: a second page duplicates the catalogue without added value for a small app.
- **Calendar grid per Room.** Rejected: richer than the brief needs and heavier to build; the brief asks to see what is free, not to read a timetable.
- **Room list with a filter (chosen).** Simplest surface that covers both browsing and availability.
