# Pessimistic lock on the Room to prevent double-booking

Two **User**s may try to book the same **Room** for overlapping times at the same moment. Checking for an overlapping **Booking** and then inserting a new one is a read-then-write race: under concurrency both checks can pass and produce exactly the double-booking the brief complains about. We decided that creating a **Booking** runs inside one transaction that takes a pessimistic lock on the **Room** row (`SELECT … FOR UPDATE` via JPA), so the overlap check and the insert are atomic per **Room**. Concurrent attempts for the same **Room** serialize; the second sees the first and fails the overlap check.

## Considered Options

- **Application check only.** Rejected: no locking means simultaneous requests can both pass the overlap check, which is the exact failure the brief reports.
- **Database constraint on overlaps.** Rejected: H2 cannot express interval-overlap as a constraint, so it is not practicable here.
- **Optimistic lock + retry.** Rejected: correct but needs extra retry and conflict-handling code for the same outcome the pessimistic lock gives directly.
- **Pessimistic lock on the Room (chosen).** Simplest way to be genuinely correct on H2.

## Consequences

- **Booking** creation must be transactional.
- Locking is per **Room**, so bookings on different **Room**s do not block each other.
- The loser of a concurrent conflict (or any overlap) is refused with a clear message stating the **Room** is not available on that slot.
- Acceptance criterion: an automated test must prove that two simultaneous overlapping **Booking** attempts for the same **Room** result in exactly one **Booking** and one conflict.
