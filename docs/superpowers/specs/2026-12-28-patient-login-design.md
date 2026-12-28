# Patient login and real bookings

**Why:** the app should work from start to finish: a patient books, the doctor sees them and prescribes, and the patient gets the result. Today no login leads to the patient screens and bookings are not saved.

## Approaches
- **Patients sign up themselves (chosen).** Works right away; anyone at the computer can make an account.
- **Staff create accounts.** More control, but the IT Admin login and account screens would have to be built first.

## What it does
- **Sign up:** a "New patient? Sign up" button on the login page asks for name, date of birth, gender and password, then shows a 6-digit ID to log in with.
- **Booking:** doctor (from the saved doctor accounts), date, time, reason. Name, age and gender come from the account. Times are every half hour from 9:00 to 17:00; past and taken times are not offered.
- **Patients:** "My Appointments" lists their bookings and cancels upcoming ones. "Completed Consultations" shows their own prescriptions. Log Out works.
- **Doctors:** every list shows only their own patients. Records with no doctor (made before this change) stay visible to all doctors.
- **Starting late:** doctors can start any unseen visit from today, not only ones that have yet to begin. Otherwise a doctor one minute late could never see the patient.
- **Sample patient "San"** is no longer re-added at launch.
- **Passwords:** patient passwords are stored as salted hashes. `Patient.bin` is ignored by git; the data files already tracked stay as they are.

## Constraints
- Existing `.bin` files must stay readable: saved classes keep their `serialVersionUID`, and new fields must accept being empty in old records.
- A save must write the full list, not only the records the current doctor can see.
- Data stays on one computer; patient and doctor use the same one.

## Not included
Payments, medicine orders, test booking, video calls, "forgot password", and changing how doctor and lab passwords are stored.

## Left to the builder
Screen layout, class names and test tooling.
