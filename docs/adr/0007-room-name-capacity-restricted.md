# A Room has a name, a capacity and a restricted flag

A **Room** is described by a unique `name`, a `capacity`, and a boolean `restricted` that marks it as a **Restricted Room**. `capacity` is shown to help a **User** choose a **Room**, but no booking rule depends on it — there is no attendee count and no capacity check. The brief asks for named, bookable rooms and for some rooms to be reserved for `Staff`; `capacity` earns its place as a choosing aid without adding rules.

## Considered Options

- **Minimal: name + restricted only.** Rejected: capacity is cheap to carry and genuinely helps a **User** choose, even though nothing enforces it.
- **Rich: name, capacity, location/building, equipment, description.** Rejected: the brief mentions none of these; this invents requirements.
- **Name, capacity, restricted (chosen).** Covers naming, restriction, and choosing, nothing more.

## Consequences

- `name` is unique.
- `capacity` is display-only; it must not gate or affect any **Booking**.
- A **Restricted Room** is visible to every **User** in the room list, but a `Student` attempt to book it is refused with a clear message stating that only **Staff** may book a **Restricted Room** (no **Booking** created).
