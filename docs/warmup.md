\# Warm-up (2026-12-13)

Prompt : "Build a page to book a room"

You confirmed only the HTTP seam and "full booking rules." Everything below I decided alone.

Domain \& structure

\- Used Room and Booking as the domain terms; did not create GLOSSARY.md or an ADR.

\- Split code into room/ and booking/ packages; no service layer.

\- Modeled Room with only id, name, capacity (no location, building, equipment, description).

\- Made room name unique.

\- Modeled Booking with free-text booker, date, startTime, endTime, and a Room reference.

\- No accounts, user identity, owner concept, booking status, notes, or created timestamp.

\- No cancellation or global booking history, despite the app description mentioning cancel.

Booking rules

\- A booking occupies only one date; no cross-midnight or multi-day bookings.

\- Overlap means same room + same date + intersecting half-open time ranges; back-to-back bookings are allowed.

\- Overlap detection lives in the controller, not a domain/service object.

\- No locking or DB constraint, so concurrent requests could both pass the overlap check.

\- Validation uses a separate mutable BookingForm, not the entity or a record.

\- Name uses @NotBlank; date/times use @NotNull; end-after-start uses @AssertTrue.

\- Past dates are allowed; no @FutureOrPresent.

\- Booker names are not trimmed before storage.

\- No capacity or attendee-count enforcement.

HTTP behavior

\- roomId is a hidden request parameter, not part of the form object.

\- Validation failures re-render the form with HTTP 200 instead of POST-Redirect-GET.

\- Exact error copy: "Your name is required", "End time must be after start time", "This room is already booked during that time".

\- Missing rooms/bookings return 404 via @ResponseStatus and Spring's default error page.

\- A nonexistent roomId is checked before validation errors are handled.

\- URLs: /rooms, /rooms/{id}/book, POST /bookings, /bookings/{id}.

\- / redirects to /rooms.

\- No authentication, authorization, or CSRF handling.

Room list / availability

\- Availability filtering applies only when date, start, and end are all present and end is after start.

\- Partial or invalid filter input silently shows all rooms instead of an error.

\- "Available" means no overlapping booking for that room and slot.

\- Room list links the room name directly to its booking page.

Booking page

\- Shows all existing bookings for the room across all dates, ordered by date then start time.

\- Does not filter existing bookings to the currently selected date.

\- No calendar, date-specific schedule, or availability preview on the page.

\- Server-rendered Thymeleaf only; no JavaScript.

Data \& UI

\- Seeded exactly Hall A (30), Hall B (20), and Lab 1 (16) at startup when the table is empty.

\- Seeder runs in tests as well as production.

\- Chose a single-card layout, custom CSS palette, system fonts, and "seats" wording.

\- Display raw ISO dates/times; no locale-aware formatting or i18n.

\- English-only copy.

\- Kept spring.jpa.open-in-view at its default, leaving the warning.

Tests \& tooling

\- Tested at the HTTP seam with @SpringBootTest, @AutoConfigureMockMvc, real H2, and @Transactional rollback.

\- Did not use @WebMvcTest, mocked repositories, or a separate availability/service seam.

\- Chose the specific test cases and left 404s, invalid formats, concurrency, capacity, and no-filter list behavior untested.

\- Chose seed names distinct from fixture room names to avoid unique-constraint clashes.

\- Used field injection in tests, constructor injection in production code.

\- Did not add equals/hashCode to entities.

\- Added no dependencies.

\- Did not commit anything.

