# IT Admin login and account management

**Why:** run the app without changing code: add a doctor, help someone who forgot their password, block an account.

## Approaches for the first IT Admin
- **Set up on first use (chosen).** No password in the public repository; whoever opens the app first on a computer becomes its admin.
- **Ready-made account.** Quicker for a demo, but its password can be read on GitHub.

## What it does
- **First use:** while no IT Admin exists, the login page shows "Set up IT Admin". IT Admin IDs have 3 digits, from 101.
- **User Accounts:** lists everyone with ID, name, role and status; filter by role, search by name or ID.
- **Create account:** doctors, lab technicians and IT Admins get a new ID and a temporary password. New doctors appear in patient booking.
- **Reset password:** shows a new temporary password once, for any role.
- **Temporary passwords** must be changed at the next login.
- **Turn off / on:** a turned-off person cannot log in, and patients cannot book a turned-off doctor. Nothing is deleted. Admins cannot turn off their own account.
- **Staff passwords** saved as plain text are turned into salted hashes at the next launch and keep working.
- The other dashboard buttons open their existing sample screens.

## Constraints
- Old `.bin` files stay readable, so new fields must mean "active" and "no change needed" when empty.
- `ItAdmin.bin` is ignored by git.

## Not included
Pharmacist accounts (no login yet), real versions of the FAQ, access control, backup, logs and system performance screens, and the unfinished "Admin" screen.
