# Only the owner cancels a Booking, before its startTime

A **Booking** belongs to the **User** who created it. Only that owning **User** may cancel it, and only while the current time is strictly before the **Booking**'s `startTime`. A cancelled **Booking** immediately frees its **Room**: the same **Room** and time window becomes bookable again right away. This matches the brief ("cancel if their plans change") without inventing a management role.

## Considered Options

- **Staff may cancel anyone's Booking; a Student only their own.** Rejected: a management override is not asked for, and it introduces a permission rule beyond the brief.
- **Anyone may cancel any Booking.** Rejected: nonsensical once every **Booking** has an owning **User**.
- **Owner-only, before startTime (chosen).** Clear, minimal, and matches "their plans change".

## Consequences

- Cancelling after `startTime` (or on a past date) must be rejected.
- A refused **Cancellation** (not the owner, or `startTime` already reached) shows a clear message explaining the reason and makes no change.
- A successful **Cancellation** shows a clear confirmation message.
- A cancelled **Booking** must no longer count as a conflict for the **Room**, so it has to be excluded from overlap checks and from **Availability**.
- Whether a cancelled **Booking** is removed or retained as a cancelled record is a separate storage decision.
