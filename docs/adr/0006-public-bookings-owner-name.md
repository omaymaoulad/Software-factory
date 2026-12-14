# A Room's Bookings are public, showing only the owner's name

The brief complains that "nobody knows who has a room", so attribution must be visible. On a **Room**'s page, every **Booking** for that **Room** is shown to every **User**, and the only detail exposed about the owning **User** is their name. No email, no other profile data. **Restricted Room**s remain visible to everyone in the room list (restriction applies to booking, not visibility). This directly answers the brief while keeping exposure minimal.

## Considered Options

- **Hide names except from the owner and Staff.** Rejected: it reintroduces "nobody knows who has the room" for everyone else, which is the exact complaint.
- **Show only free/occupied, no bookings.** Rejected: same problem — occupancy without attribution does not tell you who has the room.
- **Public bookings with owner name only (chosen).** Fixes the complaint with the least exposure.

## Consequences

- **Booking** views must include the owning **User**'s name.
- Only the name of the owning **User** is surfaced; other fields stay private.
