# A Booking must be well-formed and not start in the past

Every field of a **Booking** request is required. `startTime` must be strictly before `endTime`. A **Booking** whose start (`date` + `startTime`) is already in the past is rejected. Each rejection shows the **User** a clear message. This keeps the tool to reserving future slots, consistent with **Cancellation** being allowed only before `startTime`, and stops nonsense bookings of slots that already began.

## Considered Options

- **Same form rules but allow past slots.** Rejected: reserving a slot that already started is meaningless for a booking tool.
- **Form-only, no temporal rule.** Rejected: permits both past bookings and invalid intervals.
- **Required fields, `start < end`, no past start (chosen).** The minimum that makes a **Booking** meaningful.

## Consequences

- Validation must reject: missing fields, `startTime >= endTime`, and a start already in the past.
- Each rejected case needs a distinct, clear message.
