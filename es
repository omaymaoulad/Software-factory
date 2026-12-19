[1mdiff --git a/src/main/resources/static/css/style.css b/src/main/resources/static/css/style.css[m
[1mindex 007a455..9422c2c 100644[m
[1m--- a/src/main/resources/static/css/style.css[m
[1m+++ b/src/main/resources/static/css/style.css[m
[36m@@ -1,19 +1,21 @@[m
 :root {[m
     color-scheme: light;[m
[31m-    --page: #f4f6fb;[m
[31m-    --surface: #ffffff;[m
[31m-    --ink: #18233c;[m
[31m-    --muted: #5c6884;[m
[31m-    --line: #d9e0ed;[m
[31m-    --brand: #2454c7;[m
[31m-    --brand-dark: #183b91;[m
[31m-    --brand-soft: #eaf0ff;[m
[31m-    --free: #e7f6ec;[m
[31m-    --free-ink: #17643a;[m
[31m-    --booked: #fff0d6;[m
[31m-    --booked-ink: #8a4a00;[m
[31m-    --restricted: #fde9ed;[m
[31m-    --restricted-ink: #9b2b3d;[m
[32m+[m[32m    --page: #f5ede0;[m
[32m+[m[32m    --surface: #fffaf2;[m
[32m+[m[32m    --ink: #4a3426;[m
[32m+[m[32m    --muted: #7a614b;[m
[32m+[m[32m    --line: #e0cfb8;[m
[32m+[m[32m    --brown: #4a3426;[m
[32m+[m[32m    --brown-dark: #342318;[m
[32m+[m[32m    --caramel: #b07d4f;[m
[32m+[m[32m    --caramel-soft: #f2e3cf;[m
[32m+[m[32m    --free: #e3efdc;[m
[32m+[m[32m    --free-ink: #3f6b3a;[m
[32m+[m[32m    --taken: #c96b4f;[m
[32m+[m[32m    --taken-soft: #f6e2d9;[m
[32m+[m[32m    --taken-ink: #8c3d29;[m
[32m+[m[32m    --gold: #8a6514;[m
[32m+[m[32m    --gold-soft: #f5e8c8;[m
 }[m
 [m
 * {[m
[36m@@ -28,24 +30,32 @@[m [mbody {[m
     line-height: 1.5;[m
 }[m
 [m
[32m+[m[32mh1,[m
[32m+[m[32mh2,[m
[32m+[m[32mh3 {[m
[32m+[m[32m    font-family: Georgia, "Times New Roman", serif;[m
[32m+[m[32m    font-weight: 700;[m
[32m+[m[32m}[m
[32m+[m
 .site-header {[m
[31m-    background: var(--surface);[m
[31m-    border-bottom: 1px solid var(--line);[m
[32m+[m[32m    background: var(--brown);[m
[32m+[m[32m    border-bottom: 3px solid var(--caramel);[m
 }[m
 [m
 .site-nav {[m
     max-width: 1100px;[m
     margin: 0 auto;[m
[31m-    padding: 0.75rem 1rem;[m
[32m+[m[32m    padding: 0.85rem 1rem;[m
     display: flex;[m
     flex-wrap: wrap;[m
     align-items: center;[m
     justify-content: space-between;[m
[31m-    gap: 0.75rem 1rem;[m
[32m+[m[32m    gap: 0.5rem 1rem;[m
[32m+[m[32m    color: var(--surface);[m
 }[m
 [m
 .nav-link {[m
[31m-    color: var(--brand-dark);[m
[32m+[m[32m    color: var(--surface);[m
     font-size: 1.1rem;[m
     font-weight: 700;[m
     text-decoration: none;[m
[36m@@ -53,9 +63,17 @@[m [mbody {[m
 [m
 .nav-link:hover,[m
 .nav-link:focus-visible {[m
[32m+[m[32m    color: var(--caramel-soft);[m
     text-decoration: underline;[m
 }[m
 [m
[32m+[m[32m.current-user {[m
[32m+[m[32m    display: flex;[m
[32m+[m[32m    flex-wrap: wrap;[m
[32m+[m[32m    align-items: center;[m
[32m+[m[32m    gap: 0.35rem 0.75rem;[m
[32m+[m[32m}[m
[32m+[m
 .current-user-form {[m
     display: flex;[m
     flex-wrap: wrap;[m
[36m@@ -84,20 +102,43 @@[m [mbody {[m
     padding: 1.5rem 1rem 3rem;[m
 }[m
 [m
[32m+[m[32m.rooms-hero,[m
[32m+[m[32m.welcome-intro {[m
[32m+[m[32m    margin: 0 0 1.75rem;[m
[32m+[m[32m    padding: 1.75rem;[m
[32m+[m[32m    border: 1px solid var(--line);[m
[32m+[m[32m    border-radius: 1rem;[m
[32m+[m[32m    background: var(--surface);[m
[32m+[m[32m    box-shadow: 0 8px 20px rgba(74, 52, 38, 0.08);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.hero-title {[m
[32m+[m[32m    margin: 0 0 0.35rem;[m
[32m+[m[32m    font-size: clamp(2rem, 5vw, 3rem);[m
[32m+[m[32m    color: var(--brown);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.hero-subtitle {[m
[32m+[m[32m    margin: 0;[m
[32m+[m[32m    color: var(--muted);[m
[32m+[m[32m    font-size: 1.1rem;[m
[32m+[m[32m}[m
[32m+[m
 h1 {[m
     margin: 0 0 1rem;[m
[31m-    font-size: 1.8rem;[m
[32m+[m[32m    font-size: 2rem;[m
 }[m
 [m
 h2 {[m
     margin: 1.75rem 0 0.75rem;[m
[31m-    font-size: 1.25rem;[m
[32m+[m[32m    font-size: 1.4rem;[m
 }[m
 [m
 p {[m
     margin: 0.5rem 0 1rem;[m
 }[m
 [m
[32m+[m[32m.room-controls,[m
 .filter-form,[m
 .booking-form,[m
 .availability-form {[m
[36m@@ -106,22 +147,32 @@[m [mp {[m
     align-items: end;[m
     gap: 0.75rem 1rem;[m
     margin: 0 0 1.5rem;[m
[31m-    padding: 1rem;[m
[32m+[m[32m    padding: 1.25rem;[m
     background: var(--surface);[m
     border: 1px solid var(--line);[m
[31m-    border-radius: 0.75rem;[m
[32m+[m[32m    border-radius: 0.85rem;[m
[32m+[m[32m    box-shadow: 0 5px 14px rgba(74, 52, 38, 0.06);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.field {[m
[32m+[m[32m    display: flex;[m
[32m+[m[32m    flex-direction: column;[m
[32m+[m[32m    min-width: 0;[m
 }[m
 [m
[32m+[m[32m.room-controls label,[m
 .filter-form label,[m
 .booking-form label,[m
 .availability-form label {[m
     display: block;[m
[31m-    margin-bottom: 0.25rem;[m
[32m+[m[32m    margin-bottom: 0.3rem;[m
     font-size: 0.85rem;[m
[31m-    font-weight: 600;[m
[32m+[m[32m    font-weight: 700;[m
     color: var(--muted);[m
 }[m
 [m
[32m+[m[32m.room-controls input,[m
[32m+[m[32m.room-controls select,[m
 .filter-form input,[m
 .booking-form input,[m
 .availability-form input {[m
[36m@@ -129,38 +180,111 @@[m [mp {[m
     padding: 0.55rem 0.65rem;[m
     border: 1px solid var(--line);[m
     border-radius: 0.45rem;[m
[31m-    background: var(--surface);[m
[31m-    color: inherit;[m
[32m+[m[32m    background: var(--page);[m
[32m+[m[32m    color: var(--ink);[m
     font: inherit;[m
 }[m
 [m
 button,[m
 .button-link {[m
     display: inline-block;[m
[31m-    padding: 0.55rem 1rem;[m
[31m-    border: 1px solid var(--brand-dark);[m
[31m-    border-radius: 0.45rem;[m
[31m-    background: var(--brand);[m
[31m-    color: #ffffff;[m
[32m+[m[32m    padding: 0.6rem 1.1rem;[m
[32m+[m[32m    border: 1px solid var(--brown-dark);[m
[32m+[m[32m    border-radius: 0.5rem;[m
[32m+[m[32m    background: var(--brown);[m
[32m+[m[32m    color: var(--surface);[m
     font: inherit;[m
[31m-    font-weight: 600;[m
[32m+[m[32m    font-weight: 700;[m
     text-align: center;[m
     text-decoration: none;[m
     cursor: pointer;[m
[32m+[m[32m    transition: background 0.15s ease, transform 0.15s ease;[m
 }[m
 [m
 button:hover,[m
 .button-link:hover,[m
 button:focus-visible,[m
 .button-link:focus-visible {[m
[31m-    background: var(--brand-dark);[m
[32m+[m[32m    background: var(--brown-dark);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.rooms-count {[m
[32m+[m[32m    margin: 0 0 1rem;[m
[32m+[m[32m    font-weight: 700;[m
[32m+[m[32m    color: var(--muted);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.rooms-grid,[m
[32m+[m[32m.user-cards {[m
[32m+[m[32m    display: grid;[m
[32m+[m[32m    grid-template-columns: repeat(auto-fill, minmax(15rem, 1fr));[m
[32m+[m[32m    gap: 1.25rem;[m
[32m+[m[32m    margin: 0 0 1.5rem;[m
[32m+[m[32m    padding: 0;[m
[32m+[m[32m    list-style: none;[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.room-card,[m
[32m+[m[32m.user-card {[m
[32m+[m[32m    padding: 1.25rem;[m
[32m+[m[32m    background: var(--surface);[m
[32m+[m[32m    border: 1px solid var(--line);[m
[32m+[m[32m    border-radius: 0.9rem;[m
[32m+[m[32m    box-shadow: 0 6px 18px rgba(74, 52, 38, 0.1);[m
[32m+[m[32m    transition: transform 0.15s ease, box-shadow 0.15s ease, border-color 0.15s ease;[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.room-card:hover,[m
[32m+[m[32m.user-card:hover {[m
[32m+[m[32m    transform: translateY(-3px);[m
[32m+[m[32m    border-color: var(--caramel);[m
[32m+[m[32m    box-shadow: 0 12px 24px rgba(74, 52, 38, 0.16);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.room-card-name {[m
[32m+[m[32m    margin: 0 0 0.6rem;[m
[32m+[m[32m    font-size: 1.35rem;[m
[32m+[m[32m    color: var(--brown);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.room-card-capacity,[m
[32m+[m[32m.room-card-restricted {[m
[32m+[m[32m    margin: 0.25rem 0;[m
[32m+[m[32m    color: var(--muted);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.room-card-restricted {[m
[32m+[m[32m    margin: 0.75rem 0 1rem;[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.room-card .button-link {[m
[32m+[m[32m    width: 100%;[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.user-card {[m
[32m+[m[32m    display: flex;[m
[32m+[m[32m    flex-direction: column;[m
[32m+[m[32m    gap: 0.3rem;[m
[32m+[m[32m    background: var(--caramel-soft);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.user-card-name {[m
[32m+[m[32m    font-family: Georgia, "Times New Roman", serif;[m
[32m+[m[32m    font-size: 1.2rem;[m
[32m+[m[32m    font-weight: 700;[m
[32m+[m[32m    color: var(--brown);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.user-card-role {[m
[32m+[m[32m    color: var(--muted);[m
[32m+[m[32m    font-size: 0.9rem;[m
 }[m
 [m
 table {[m
     width: 100%;[m
     margin: 0 0 1.5rem;[m
     border: 1px solid var(--line);[m
[31m-    border-radius: 0.75rem;[m
[32m+[m[32m    border-radius: 0.85rem;[m
     border-collapse: separate;[m
     border-spacing: 0;[m
     overflow: hidden;[m
[36m@@ -175,8 +299,8 @@[m [mtd {[m
 }[m
 [m
 thead th {[m
[31m-    background: var(--brand-soft);[m
[31m-    color: var(--brand-dark);[m
[32m+[m[32m    background: var(--caramel-soft);[m
[32m+[m[32m    color: var(--brown);[m
     font-size: 0.78rem;[m
     letter-spacing: 0.05em;[m
     text-transform: uppercase;[m
[36m@@ -187,44 +311,67 @@[m [mtbody tr:last-child td {[m
 }[m
 [m
 tbody tr:hover {[m
[31m-    background: #f7f9ff;[m
[32m+[m[32m    background: var(--caramel-soft);[m
 }[m
 [m
 td a,[m
 .back-link a {[m
[31m-    color: var(--brand);[m
[31m-    font-weight: 600;[m
[31m-    text-decoration: none;[m
[32m+[m[32m    color: var(--brown);[m
[32m+[m[32m    font-weight: 700;[m
[32m+[m[32m    text-decoration: underline;[m
[32m+[m[32m    text-decoration-color: var(--caramel);[m
 }[m
 [m
 td a:hover,[m
 .back-link a:hover {[m
[31m-    text-decoration: underline;[m
[32m+[m[32m    color: var(--brown-dark);[m
 }[m
 [m
 .badge {[m
     display: inline-block;[m
[31m-    padding: 0.15rem 0.55rem;[m
[32m+[m[32m    padding: 0.2rem 0.65rem;[m
     border-radius: 999px;[m
[31m-    background: #edf0f6;[m
[31m-    color: var(--muted);[m
[32m+[m[32m    background: var(--caramel-soft);[m
[32m+[m[32m    color: var(--brown);[m
     font-size: 0.78rem;[m
     font-weight: 700;[m
 }[m
 [m
 .badge-restricted {[m
[31m-    border: 1px solid #f3bcc6;[m
[31m-    background: var(--restricted);[m
[31m-    color: var(--restricted-ink);[m
[32m+[m[32m    border: 1px solid var(--gold);[m
[32m+[m[32m    background: var(--gold-soft);[m
[32m+[m[32m    color: var(--gold);[m
 }[m
 [m
 .bookings-table tbody tr {[m
[31m-    background: var(--booked);[m
[31m-    color: var(--booked-ink);[m
[32m+[m[32m    background: var(--taken-soft);[m
[32m+[m[32m    color: var(--taken-ink);[m
 }[m
 [m
 .bookings-table tbody tr:hover {[m
[31m-    background: #ffe4b3;[m
[32m+[m[32m    background: var(--taken);[m
[32m+[m[32m    color: var(--surface);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.availability-list {[m
[32m+[m[32m    display: flex;[m
[32m+[m[32m    flex-wrap: wrap;[m
[32m+[m[32m    gap: 0.6rem;[m
[32m+[m[32m    margin: 0.75rem 0 1.25rem;[m
[32m+[m[32m    padding: 0;[m
[32m+[m[32m    list-style: none;[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.availability-range {[m
[32m+[m[32m    border: 1px solid var(--free-ink);[m
[32m+[m[32m    background: var(--free);[m
[32m+[m[32m    color: var(--free-ink);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.availability-range:hover,[m
[32m+[m[32m.availability-range:focus-visible {[m
[32m+[m[32m    background: var(--free-ink);[m
[32m+[m[32m    color: var(--surface);[m
 }[m
 [m
 .availability-table .slot-free {[m
[36m@@ -233,22 +380,57 @@[m [mtd a:hover,[m
 }[m
 [m
 .availability-table .slot-occupied {[m
[31m-    background: var(--booked);[m
[31m-    color: var(--booked-ink);[m
[32m+[m[32m    background: var(--taken-soft);[m
[32m+[m[32m    color: var(--taken-ink);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.booking-layout {[m
[32m+[m[32m    display: grid;[m
[32m+[m[32m    grid-template-columns: repeat(auto-fit, minmax(18rem, 1fr));[m
[32m+[m[32m    gap: 1.5rem;[m
[32m+[m[32m    align-items: start;[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.availability-panel,[m
[32m+[m[32m.booking-panel {[m
[32m+[m[32m    padding: 1.25rem;[m
[32m+[m[32m    background: var(--surface);[m
[32m+[m[32m    border: 1px solid var(--line);[m
[32m+[m[32m    border-radius: 0.9rem;[m
[32m+[m[32m    box-shadow: 0 6px 18px rgba(74, 52, 38, 0.08);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.availability-panel h2,[m
[32m+[m[32m.booking-panel h2 {[m
[32m+[m[32m    margin-top: 0;[m
 }[m
 [m
 .message,[m
 .empty-message {[m
     padding: 0.75rem 1rem;[m
[31m-    border-left: 4px solid var(--brand);[m
[32m+[m[32m    border-left: 4px solid var(--caramel);[m
     border-radius: 0.4rem;[m
[31m-    background: var(--brand-soft);[m
[32m+[m[32m    background: var(--caramel-soft);[m
[32m+[m[32m    color: var(--brown);[m
 }[m
 [m
 .back-link {[m
     margin-top: 1.25rem;[m
 }[m
 [m
[32m+[m[32m.site-footer {[m
[32m+[m[32m    border-top: 1px solid var(--line);[m
[32m+[m[32m    background: var(--brown);[m
[32m+[m[32m    color: var(--surface);[m
[32m+[m[32m}[m
[32m+[m
[32m+[m[32m.site-footer p {[m
[32m+[m[32m    max-width: 1100px;[m
[32m+[m[32m    margin: 0 auto;[m
[32m+[m[32m    padding: 1.25rem 1rem;[m
[32m+[m[32m    font-size: 0.9rem;[m
[32m+[m[32m}[m
[32m+[m
 @media (max-width: 640px) {[m
     .site-nav {[m
         align-items: stretch;[m
[36m@@ -258,6 +440,7 @@[m [mtd a:hover,[m
         width: 100%;[m
     }[m
 [m
[32m+[m[32m    .current-user,[m
     .current-user-form {[m
         width: 100%;[m
         align-items: stretch;[m
[36m@@ -276,12 +459,23 @@[m [mtd a:hover,[m
         padding: 1rem 0.75rem 2rem;[m
     }[m
 [m
[32m+[m[32m    .rooms-hero,[m
[32m+[m[32m    .welcome-intro {[m
[32m+[m[32m        padding: 1.25rem;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    .room-controls,[m
     .filter-form,[m
     .booking-form,[m
     .availability-form {[m
         grid-template-columns: 1fr;[m
     }[m
 [m
[32m+[m[32m    .rooms-grid,[m
[32m+[m[32m    .user-cards {[m
[32m+[m[32m        grid-template-columns: 1fr;[m
[32m+[m[32m    }[m
[32m+[m
     table {[m
         display: block;[m
         overflow-x: auto;[m
[1mdiff --git a/src/main/resources/templates/book.html b/src/main/resources/templates/book.html[m
[1mindex 88c7a8b..65a2d65 100644[m
[1m--- a/src/main/resources/templates/book.html[m
[1m+++ b/src/main/resources/templates/book.html[m
[36m@@ -13,8 +13,10 @@[m
     <section class="availability-panel">[m
         <h2>Availability</h2>[m
         <form class="availability-form" th:action="@{/rooms/{id}/book(id=${room.id})}" method="get">[m
[31m-            <label for="availability-date">Date</label>[m
[31m-            <input id="availability-date" type="date" name="date" th:value="${date}" required>[m
[32m+[m[32m            <div class="field">[m
[32m+[m[32m                <label for="availability-date">Date</label>[m
[32m+[m[32m                <input id="availability-date" type="date" name="date" th:value="${date}" required>[m
[32m+[m[32m            </div>[m
             <button type="submit">Show availability</button>[m
         </form>[m
         <div th:if="${!#strings.isEmpty(date)}">[m
[36m@@ -34,18 +36,25 @@[m
         <h2>Booking form</h2>[m
         <form class="booking-form" th:action="@{/bookings}" method="post">[m
             <input type="hidden" name="roomId" th:value="${room.id}" />[m
[31m-            <label for="date">Date</label>[m
[31m-            <input id="date" name="date" type="date" th:value="${date}" required />[m
[31m-            <label for="startTime">Start time</label>[m
[31m-            <input id="startTime" name="startTime" type="time" required />[m
[31m-            <label for="endTime">End time</label>[m
[31m-            <input id="endTime" name="endTime" type="time" required />[m
[32m+[m[32m            <div class="field">[m
[32m+[m[32m                <label for="date">Date</label>[m
[32m+[m[32m                <input id="date" name="date" type="date" th:value="${date}" required />[m
[32m+[m[32m            </div>[m
[32m+[m[32m            <div class="field">[m
[32m+[m[32m                <label for="startTime">Start time</label>[m
[32m+[m[32m                <input id="startTime" name="startTime" type="time" required />[m
[32m+[m[32m            </div>[m
[32m+[m[32m            <div class="field">[m
[32m+[m[32m                <label for="endTime">End time</label>[m
[32m+[m[32m                <input id="endTime" name="endTime" type="time" required />[m
[32m+[m[32m            </div>[m
             <button type="submit">Book</button>[m
         </form>[m
     </section>[m
 </div>[m
 <p class="back-link"><a th:href="@{/rooms/{id}(id=${room.id})}">Back to room</a></p>[m
 </main>[m
[32m+[m[32m<th:block th:insert="~{fragments/layout :: footer}"></th:block>[m
 <script>[m
 document.querySelectorAll('.availability-range').forEach(function (button) {[m
     button.addEventListener('click', function () {[m
[1mdiff --git a/src/main/resources/templates/fragments/layout.html b/src/main/resources/templates/fragments/layout.html[m
[1mindex 16afe0a..a49feb5 100644[m
[1m--- a/src/main/resources/templates/fragments/layout.html[m
[1m+++ b/src/main/resources/templates/fragments/layout.html[m
[36m@@ -15,5 +15,8 @@[m
         </span>[m
     </nav>[m
 </header>[m
[32m+[m[32m<footer class="site-footer" th:fragment="footer">[m
[32m+[m[32m    <p>Campus Room Booking - find your space.</p>[m
[32m+[m[32m</footer>[m
 </body>[m
 </html>[m
[1mdiff --git a/src/main/resources/templates/room.html b/src/main/resources/templates/room.html[m
[1mindex f621940..64bbf1a 100644[m
[1m--- a/src/main/resources/templates/room.html[m
[1m+++ b/src/main/resources/templates/room.html[m
[36m@@ -41,5 +41,6 @@[m
 [m
 <p class="back-link"><a th:href="@{/rooms}">Back to rooms</a></p>[m
 </main>[m
[32m+[m[32m<th:block th:insert="~{fragments/layout :: footer}"></th:block>[m
 </body>[m
 </html>[m
[1mdiff --git a/src/main/resources/templates/rooms.html b/src/main/resources/templates/rooms.html[m
[1mindex 8d17d2f..2e7700a 100644[m
[1m--- a/src/main/resources/templates/rooms.html[m
[1m+++ b/src/main/resources/templates/rooms.html[m
[36m@@ -7,23 +7,32 @@[m
 <body>[m
 <header th:replace="~{fragments/layout :: header}"></header>[m
 <main class="page">[m
[31m-<h1>Rooms</h1>[m
[32m+[m[32m<section class="rooms-hero">[m
[32m+[m[32m    <h1 class="hero-title">Rooms</h1>[m
[32m+[m[32m    <p class="hero-subtitle">Find a space that fits your day.</p>[m
[32m+[m[32m</section>[m
 <form class="room-controls" th:action="@{/rooms}" method="get">[m
[31m-    <label for="type">Type</label>[m
[31m-    <select id="type" name="type">[m
[31m-        <option value="all" th:selected="${selectedType == 'all'}">All</option>[m
[31m-        <option value="normal" th:selected="${selectedType == 'normal'}">Normal</option>[m
[31m-        <option value="restricted" th:selected="${selectedType == 'restricted'}">Restricted</option>[m
[31m-    </select>[m
[32m+[m[32m    <div class="field">[m
[32m+[m[32m        <label for="type">Type</label>[m
[32m+[m[32m        <select id="type" name="type">[m
[32m+[m[32m            <option value="all" th:selected="${selectedType == 'all'}">All</option>[m
[32m+[m[32m            <option value="normal" th:selected="${selectedType == 'normal'}">Normal</option>[m
[32m+[m[32m            <option value="restricted" th:selected="${selectedType == 'restricted'}">Restricted</option>[m
[32m+[m[32m        </select>[m
[32m+[m[32m    </div>[m
 [m
[31m-    <label for="name">Name</label>[m
[31m-    <input id="name" name="name" type="text" th:value="${selectedName}" />[m
[32m+[m[32m    <div class="field">[m
[32m+[m[32m        <label for="name">Name</label>[m
[32m+[m[32m        <input id="name" name="name" type="text" th:value="${selectedName}" />[m
[32m+[m[32m    </div>[m
 [m
[31m-    <label for="sort">Sort</label>[m
[31m-    <select id="sort" name="sort">[m
[31m-        <option value="name" th:selected="${selectedSort == 'name'}">Name</option>[m
[31m-        <option value="capacity" th:selected="${selectedSort == 'capacity'}">Capacity</option>[m
[31m-    </select>[m
[32m+[m[32m    <div class="field">[m
[32m+[m[32m        <label for="sort">Sort</label>[m
[32m+[m[32m        <select id="sort" name="sort">[m
[32m+[m[32m            <option value="name" th:selected="${selectedSort == 'name'}">Name</option>[m
[32m+[m[32m            <option value="capacity" th:selected="${selectedSort == 'capacity'}">Capacity</option>[m
[32m+[m[32m        </select>[m
[32m+[m[32m    </div>[m
 [m
     <button type="submit">Apply</button>[m
 </form>[m
[36m@@ -31,24 +40,15 @@[m
 <p class="rooms-count" th:text="${roomCount} + ' matching Rooms'">0 matching Rooms</p>[m
 <p class="message" th:if="${#lists.isEmpty(rooms)}">No Rooms match</p>[m
 [m
[31m-<table class="room-table" th:if="${!#lists.isEmpty(rooms)}">[m
[31m-    <thead>[m
[31m-    <tr>[m
[31m-        <th>Name</th>[m
[31m-        <th>Capacity</th>[m
[31m-        <th>Restricted</th>[m
[31m-        <th>Action</th>[m
[31m-    </tr>[m
[31m-    </thead>[m
[31m-    <tbody>[m
[31m-    <tr th:each="room : ${rooms}">[m
[31m-        <td th:text="${room.name}">Name</td>[m
[31m-        <td th:text="${room.capacity}">0</td>[m
[31m-        <td><span th:class="${room.restricted} ? 'badge badge-restricted' : null" th:text="${room.restricted} ? 'Yes' : 'No'">No</span></td>[m
[31m-        <td><a th:href="@{/rooms/{id}/book(id=${room.id})}">Book</a></td>[m
[31m-    </tr>[m
[31m-    </tbody>[m
[31m-</table>[m
[32m+[m[32m<div class="rooms-grid" th:if="${!#lists.isEmpty(rooms)}">[m
[32m+[m[32m    <article class="room-card" th:each="room : ${rooms}">[m
[32m+[m[32m        <h2 class="room-card-name" th:text="${room.name}">Name</h2>[m
[32m+[m[32m        <p class="room-card-capacity">Capacity: <span th:text="${room.capacity}">0</span></p>[m
[32m+[m[32m        <p class="room-card-restricted">Restricted Room: <span th:class="${room.restricted} ? 'badge badge-restricted' : 'badge'" th:text="${room.restricted} ? 'Yes' : 'No'">No</span></p>[m
[32m+[m[32m        <a class="button-link" th:href="@{/rooms/{id}/book(id=${room.id})}">Book</a>[m
[32m+[m[32m    </article>[m
[32m+[m[32m</div>[m
 </main>[m
[32m+[m[32m<th:block th:insert="~{fragments/layout :: footer}"></th:block>[m
 </body>[m
 </html>[m
[1mdiff --git a/src/main/resources/templates/welcome.html b/src/main/resources/templates/welcome.html[m
[1mindex 41ef4f6..b54cb6b 100644[m
[1m--- a/src/main/resources/templates/welcome.html[m
[1m+++ b/src/main/resources/templates/welcome.html[m
[36m@@ -7,20 +7,31 @@[m
 <body>[m
 <header th:replace="~{fragments/layout :: header}"></header>[m
 <main class="page">[m
[31m-<h1>Welcome</h1>[m
[31m-<p>Choose a predefined User to continue.</p>[m
[32m+[m[32m<section class="welcome-intro">[m
[32m+[m[32m    <h1>Welcome</h1>[m
[32m+[m[32m    <p>Choose a predefined User to continue.</p>[m
[32m+[m[32m</section>[m
[32m+[m[32m<ul class="user-cards">[m
[32m+[m[32m    <li class="user-card" th:each="user : ${users}">[m
[32m+[m[32m        <span class="user-card-name" th:text="${user.label()}">Alice (Student)</span>[m
[32m+[m[32m        <span class="user-card-role" th:text="${#strings.capitalize(#strings.toLowerCase(user.role.name()))}">Student</span>[m
[32m+[m[32m    </li>[m
[32m+[m[32m</ul>[m
 <form class="current-user-form" th:action="@{/current-user}" method="post">[m
[31m-    <label for="userId">Current User</label>[m
[31m-    <select id="userId" name="userId">[m
[31m-        <option value="">Choose a user</option>[m
[31m-        <option th:each="user : ${users}"[m
[31m-                th:value="${user.id}"[m
[31m-                th:text="${user.label()}"[m
[31m-                th:selected="${currentUserId != null and currentUserId == user.id}">[m
[31m-        </option>[m
[31m-    </select>[m
[32m+[m[32m    <div class="field">[m
[32m+[m[32m        <label for="userId">Current User</label>[m
[32m+[m[32m        <select id="userId" name="userId">[m
[32m+[m[32m            <option value="">Choose a user</option>[m
[32m+[m[32m            <option th:each="user : ${users}"[m
[32m+[m[32m                    th:value="${user.id}"[m
[32m+[m[32m                    th:text="${user.label()}"[m
[32m+[m[32m                    th:selected="${currentUserId != null and currentUserId == user.id}">[m
[32m+[m[32m            </option>[m
[32m+[m[32m        </select>[m
[32m+[m[32m    </div>[m
     <button type="submit">Continue</button>[m
 </form>[m
 </main>[m
[32m+[m[32m<th:block th:insert="~{fragments/layout :: footer}"></th:block>[m
 </body>[m
 </html>[m
[1mdiff --git a/src/test/java/edu/campus/booking/RedesignPageTests.java b/src/test/java/edu/campus/booking/RedesignPageTests.java[m
[1mnew file mode 100644[m
[1mindex 0000000..e906931[m
[1m--- /dev/null[m
[1m+++ b/src/test/java/edu/campus/booking/RedesignPageTests.java[m
[36m@@ -0,0 +1,131 @@[m
[32m+[m[32mpackage edu.campus.booking;[m
[32m+[m
[32m+[m[32mimport edu.campus.booking.room.RoomRepository;[m
[32m+[m[32mimport edu.campus.booking.user.CurrentUserController;[m
[32m+[m[32mimport edu.campus.booking.user.UserRepository;[m
[32m+[m[32mimport java.util.List;[m
[32m+[m[32mimport java.util.regex.Matcher;[m
[32m+[m[32mimport java.util.regex.Pattern;[m
[32m+[m[32mimport org.junit.jupiter.api.Test;[m
[32m+[m[32mimport org.springframework.beans.factory.annotation.Autowired;[m
[32m+[m[32mimport org.springframework.boot.test.context.SpringBootTest;[m
[32m+[m[32mimport org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;[m
[32m+[m[32mimport org.springframework.mock.web.MockHttpSession;[m
[32m+[m[32mimport org.springframework.test.web.servlet.MockMvc;[m
[32m+[m
[32m+[m[32mimport static org.hamcrest.MatcherAssert.assertThat;[m
[32m+[m[32mimport static org.hamcrest.Matchers.containsString;[m
[32m+[m[32mimport static org.hamcrest.Matchers.not;[m
[32m+[m[32mimport static org.junit.jupiter.api.Assertions.assertEquals;[m
[32m+[m[32mimport static org.junit.jupiter.api.Assertions.assertTrue;[m
[32m+[m[32mimport static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;[m
[32m+[m[32mimport static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;[m
[32m+[m
[32m+[m[32m@SpringBootTest[m
[32m+[m[32m@AutoConfigureMockMvc[m
[32m+[m[32mclass RedesignPageTests {[m
[32m+[m
[32m+[m[32m    private static final Pattern ROOM_CARD = Pattern.compile([m
[32m+[m[32m            "(?s)<article class=\"room-card\">(?:(?!</article>).)*?%s(?:(?!</article>).)*?</article>");[m
[32m+[m[32m    private static final Pattern USER_CARD = Pattern.compile("class=\"user-card\"");[m
[32m+[m
[32m+[m[32m    @Autowired[m
[32m+[m[32m    private MockMvc mockMvc;[m
[32m+[m
[32m+[m[32m    @Autowired[m
[32m+[m[32m    private RoomRepository roomRepository;[m
[32m+[m
[32m+[m[32m    @Autowired[m
[32m+[m[32m    private UserRepository userRepository;[m
[32m+[m
[32m+[m[32m    @Test[m
[32m+[m[32m    void roomsPageShowsRoomsAsCardsWithNameCapacityRestrictedBadgeAndBookButton() throws Exception {[m
[32m+[m[32m        String html = mockMvc.perform(get("/rooms").session(sessionWithCurrentUser()))[m
[32m+[m[32m                .andExpect(status().isOk())[m
[32m+[m[32m                .andReturn().getResponse().getContentAsString();[m
[32m+[m
[32m+[m[32m        assertThat(html, containsString("class=\"rooms-grid\""));[m
[32m+[m[32m        assertThat(html, not(containsString("class=\"room-table\"")));[m
[32m+[m[32m        assertThat(html, containsString("<h1 class=\"hero-title\">Rooms</h1>"));[m
[32m+[m
[32m+[m[32m        String restrictedCard = cardContaining(html, "Lab 1");[m
[32m+[m[32m        assertThat(restrictedCard, containsString("16"));[m
[32m+[m[32m        assertThat(restrictedCard, containsString("Yes"));[m
[32m+[m[32m        assertThat(restrictedCard, containsString("badge badge-restricted"));[m
[32m+[m[32m        assertThat(restrictedCard, containsString("Restricted Room"));[m
[32m+[m[32m        assertThat(restrictedCard, containsString(">Book</a>"));[m
[32m+[m
[32m+[m[32m        String normalCard = cardContaining(html, "Hall A");[m
[32m+[m[32m        assertThat(normalCard, containsString("30"));[m
[32m+[m[32m        assertThat(normalCard, containsString("No"));[m
[32m+[m[32m        assertThat(normalCard, not(containsString("badge-restricted")));[m
[32m+[m[32m        assertThat(normalCard, containsString(">Book</a>"));[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    @Test[m
[32m+[m[32m    void welcomePageShowsEveryPredefinedUserAsACard() throws Exception {[m
[32m+[m[32m        String html = mockMvc.perform(get("/welcome"))[m
[32m+[m[32m                .andExpect(status().isOk())[m
[32m+[m[32m                .andReturn().getResponse().getContentAsString();[m
[32m+[m
[32m+[m[32m        Matcher cards = USER_CARD.matcher(html);[m
[32m+[m[32m        int cardCount = 0;[m
[32m+[m[32m        while (cards.find()) {[m
[32m+[m[32m            cardCount++;[m
[32m+[m[32m        }[m
[32m+[m[32m        assertEquals(userRepository.count(), cardCount);[m
[32m+[m[32m        for (String label : userRepository.findAll().stream().map(user -> user.label()).toList()) {[m
[32m+[m[32m            assertThat(html, containsString(label));[m
[32m+[m[32m        }[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    @Test[m
[32m+[m[32m    void everyPageRendersTheSharedFooter() throws Exception {[m
[32m+[m[32m        MockHttpSession session = sessionWithCurrentUser();[m
[32m+[m[32m        String roomId = String.valueOf(roomRepository.findAll().getFirst().getId());[m
[32m+[m
[32m+[m[32m        for (String path : List.of("/welcome", "/rooms", "/rooms/" + roomId, "/rooms/" + roomId + "/book")) {[m
[32m+[m[32m            String html = mockMvc.perform(get(path).session(session))[m
[32m+[m[32m                    .andExpect(status().isOk())[m
[32m+[m[32m                    .andReturn().getResponse().getContentAsString();[m
[32m+[m[32m            assertThat(path, html, containsString("<footer class=\"site-footer\""));[m
[32m+[m[32m        }[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    @Test[m
[32m+[m[32m    void formLabelsAreGroupedAboveTheirControls() throws Exception {[m
[32m+[m[32m        MockHttpSession session = sessionWithCurrentUser();[m
[32m+[m[32m        String roomId = String.valueOf(roomRepository.findAll().getFirst().getId());[m
[32m+[m
[32m+[m[32m        for (String path : List.of("/welcome", "/rooms", "/rooms/" + roomId + "/book")) {[m
[32m+[m[32m            String html = mockMvc.perform(get(path).session(session))[m
[32m+[m[32m                    .andExpect(status().isOk())[m
[32m+[m[32m                    .andReturn().getResponse().getContentAsString();[m
[32m+[m
[32m+[m[32m            for (String field : List.of("userId", "type", "name", "sort", "date", "startTime", "endTime")) {[m
[32m+[m[32m                if (!html.contains("for=\"" + field + "\"")) {[m
[32m+[m[32m                    continue;[m
[32m+[m[32m                }[m
[32m+[m[32m                Pattern grouped = Pattern.compile([m
[32m+[m[32m                        "(?s)<div class=\"field\">\\s*<label for=\"" + field + "\">[^<]*</label>\\s*"[m
[32m+[m[32m                                + "<(?:input|select)\\b[^>]*id=\"" + field + "\"");[m
[32m+[m[32m                assertTrue(grouped.matcher(html).find(), path + ": " + field + " label is not above its control");[m
[32m+[m[32m            }[m
[32m+[m[32m        }[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    private MockHttpSession sessionWithCurrentUser() {[m
[32m+[m[32m        MockHttpSession session = new MockHttpSession();[m
[32m+[m[32m        session.setAttribute(CurrentUserController.CURRENT_USER_ID_SESSION_KEY,[m
[32m+[m[32m                userRepository.findAll().getFirst().getId());[m
[32m+[m[32m        return session;[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    private static String cardContaining(String html, String roomName) {[m
[32m+[m[32m        Pattern withRoom = Pattern.compile([m
[32m+[m[32m                String.format(ROOM_CARD.pattern(), Pattern.quote(roomName)));[m
[32m+[m[32m        Matcher matchingCard = withRoom.matcher(html);[m
[32m+[m[32m        assertTrue(matchingCard.find(), "No Room card for " + roomName);[m
[32m+[m[32m        return matchingCard.group();[m
[32m+[m[32m    }[m
[32m+[m[32m}[m
[1mdiff --git a/src/test/java/edu/campus/booking/WarmStyleSheetTests.java b/src/test/java/edu/campus/booking/WarmStyleSheetTests.java[m
[1mnew file mode 100644[m
[1mindex 0000000..10d8d29[m
[1m--- /dev/null[m
[1m+++ b/src/test/java/edu/campus/booking/WarmStyleSheetTests.java[m
[36m@@ -0,0 +1,75 @@[m
[32m+[m[32mpackage edu.campus.booking;[m
[32m+[m
[32m+[m[32mimport java.util.Locale;[m
[32m+[m[32mimport java.util.regex.Matcher;[m
[32m+[m[32mimport java.util.regex.Pattern;[m
[32m+[m[32mimport org.junit.jupiter.api.Test;[m
[32m+[m[32mimport org.springframework.beans.factory.annotation.Autowired;[m
[32m+[m[32mimport org.springframework.boot.test.context.SpringBootTest;[m
[32m+[m[32mimport org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;[m
[32m+[m[32mimport org.springframework.test.web.servlet.MockMvc;[m
[32m+[m
[32m+[m[32mimport static org.hamcrest.MatcherAssert.assertThat;[m
[32m+[m[32mimport static org.hamcrest.Matchers.containsString;[m
[32m+[m[32mimport static org.junit.jupiter.api.Assertions.assertFalse;[m
[32m+[m[32mimport static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;[m
[32m+[m[32mimport static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;[m
[32m+[m
[32m+[m[32m@SpringBootTest[m
[32m+[m[32m@AutoConfigureMockMvc[m
[32m+[m[32mclass WarmStyleSheetTests {[m
[32m+[m
[32m+[m[32m    private static final Pattern HEX_COLOUR = Pattern.compile("#([0-9a-fA-F]{6}|[0-9a-fA-F]{3})\\b");[m
[32m+[m[32m    private static final Pattern NAMED_BLUE = Pattern.compile([m
[32m+[m[32m            "(?i)\\b(blue|navy|azure|teal|cyan|aqua|indigo|slateblue|steelblue|royalblue|dodgerblue|"[m
[32m+[m[32m                    + "cornflowerblue|darkblue|lightblue|aliceblue|cadetblue|skyblue|turquoise)\\b");[m
[32m+[m
[32m+[m[32m    @Autowired[m
[32m+[m[32m    private MockMvc mockMvc;[m
[32m+[m
[32m+[m[32m    @Test[m
[32m+[m[32m    void styleSheetIsServedWithWarmPaletteAndNoBlue() throws Exception {[m
[32m+[m[32m        String css = mockMvc.perform(get("/css/style.css"))[m
[32m+[m[32m                .andExpect(status().isOk())[m
[32m+[m[32m                .andReturn().getResponse().getContentAsString()[m
[32m+[m[32m                .toLowerCase(Locale.ROOT);[m
[32m+[m
[32m+[m[32m        for (String warmColour : new String[]{"#f5ede0", "#fffaf2", "#4a3426", "#b07d4f"}) {[m
[32m+[m[32m            assertThat(css, containsString(warmColour));[m
[32m+[m[32m        }[m
[32m+[m[32m        assertFalse(containsBlue(css), "local stylesheet contains a blue colour");[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    @Test[m
[32m+[m[32m    void styleSheetUsesNoExternalResources() throws Exception {[m
[32m+[m[32m        String css = mockMvc.perform(get("/css/style.css"))[m
[32m+[m[32m                .andExpect(status().isOk())[m
[32m+[m[32m                .andReturn().getResponse().getContentAsString()[m
[32m+[m[32m                .toLowerCase(Locale.ROOT);[m
[32m+[m
[32m+[m[32m        assertFalse(css.contains("@import"), "local stylesheet imports another stylesheet");[m
[32m+[m[32m        assertFalse(css.contains("http://") || css.contains("https://"),[m
[32m+[m[32m                "local stylesheet references an external URL");[m
[32m+[m[32m    }[m
[32m+[m
[32m+[m[32m    private static boolean containsBlue(String css) {[m
[32m+[m[32m        if (NAMED_BLUE.matcher(css).find()) {[m
[32m+[m[32m            return true;[m
[32m+[m[32m        }[m
[32m+[m[32m        Matcher colours = HEX_COLOUR.matcher(css);[m
[32m+[m[32m        while (colours.find()) {[m
[32m+[m[32m            String hex = colours.group(1);[m
[32m+[m[32m            if (hex.length() == 3) {[m
[32m+[m[32m                hex = "" + hex.charAt(0) + hex.charAt(0) + hex.charAt(1) + hex.charAt(1)[m
[32m+[m[32m                        + hex.charAt(2) + hex.charAt(2);[m
[32m+[m[32m            }[m
[32m+[m[32m            int red = Integer.parseInt(hex.substring(0, 2), 16);[m
[32m+[m[32m            int green = Integer.parseInt(hex.substring(2, 4), 16);[m
[32m+[m[32m            int blue = Integer.parseInt(hex.substring(4, 6), 16);[m
[32m+[m[32m            if (blue >= red && blue >= green && blue - Math.min(red, green) >= 5) {[m
[32m+[m[32m                return true;[m
[32m+[m[32m            }[m
[32m+[m[32m        }[m
[32m+[m[32m        return false;[m
[32m+[m[32m    }[m
[32m+[m[32m}[m
