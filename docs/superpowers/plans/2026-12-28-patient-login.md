# Patient Login Implementation Plan

**Goal:** patients sign up, log in and book real appointments that only the chosen doctor sees.

**Architecture:** the rules live in small classes with no screens (`Passwords`, `PatientAccounts`, `Bookings`), so they can be tested. `Session` holds who is logged in; doctor lists ask it which records to show. Storage stays in `GenericFileManager`.

**Tech stack:** Java 21, JavaFX 21, JUnit 5. **Spec:** `docs/superpowers/specs/2026-12-28-patient-login-design.md`

## Global constraints
- Old `.bin` files stay readable; "no doctor" is an empty `doctorId`.
- Filter only what is shown. Always save the full list.
- Tests set `telemedicine.data` to a temporary folder and never touch real data.

## Review focus
- Slot taken between choosing and booking: refuse, save nothing.
- Doctor moved a visit to an odd time (10:10): 10:00 and 10:30 are both taken.
- Patient already busy at that time with another doctor: not offered.
- Patient cancels someone else's, a past or a seen visit: refused.
- Doctor starts a few minutes late: today's unseen visits can still be started.

## Tasks
- [x] 1. `Passwords.hash/matches`, `Patient`, `PatientAccounts.signUp/logIn` (IDs from 100001). Test: `PatientAccountsTest`
- [x] 2. `doctorId`, `doctorName`, `patientId` on `Appointment` and `Prescription`; `Bookings.freeTimes/book/forPatient/cancel/statusOf`. Test: `BookingsTest`
- [x] 3. `Session`, login for 6-digit IDs, sign-up screen, patient dashboard with Log Out
- [x] 4. Booking, My Appointments and Completed Consultations screens
- [x] 5. Doctor lists show own patients only; stop re-adding the sample appointment
- [x] 6. Run the whole path through the real screens, plus the earlier checks
