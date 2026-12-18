Status: Superseded by ADR-0013

# Free slots shown as an hourly grid

To show when a **Room** is free for a day, we compared two prototypes on branch `prototype/free-slots`. We chose the hourly grid because the whole day is visible at a glance. The grid maps **Opening Hours** (`08:00–18:00`) into hourly slots so a **User** can see free and occupied times without reading time ranges.

## Considered Options

- **Hourly grid (chosen).** Whole day visible at a glance; free vs occupied slots are easy to scan.
- **Alternative prototype on `prototype/free-slots` (rejected).** Did not show the whole day at a glance.
