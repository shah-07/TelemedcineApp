# Telemedicine App

A simple desktop app for a small online clinic, made as a 200-level university course project with Java 21 and JavaFX. Patients book doctors, doctors prescribe, and the lab, pharmacy, accountant, CEO and IT admin each have their own dashboard.

| Patient | Doctor |
|---|---|
| ![Patient bills](docs/screenshots/patient.png) | ![Doctor messages](docs/screenshots/doctor.png) |
| **CEO** | **IT Admin** |
| ![Appointment statistics](docs/screenshots/ceo.png) | ![System performance](docs/screenshots/it-admin.png) |

## Run it

You need JDK 21 and Maven.

```bash
mvn clean javafx:run
```

Run the tests:

```bash
mvn test
```

## Log in

| Role | ID | Password |
|---|---|---|
| Doctor | `1001` | `123456` |
| Doctor | `1002` | `234567` |
| Lab Technician | `10001` | `123456` |
| Lab Technician | `10002` | `234567` |
| Pharmacist | `201` | `123456` |
| Accountant | `301` | `123456` |
| CEO | `401` | `123456` |
| Patient | Click **New patient? Sign up** | You choose it |
| IT Admin | Click **Set up IT Admin** the first time | You choose it |
| Guest | Click **Continue as Guest** | None |

## What each user can do

- **Guest:** search doctors, see fees and services, check symptoms, read articles, ask a question
- **Patient:** book and cancel appointments, consult a free doctor now, book lab tests and see results, order medicines, pay bills, ask for refunds, rate doctors
- **Doctor:** see own appointments, reschedule or cancel them, write notes, prescribe medicines, send patients to the lab, save prescriptions as PDF
- **Lab Technician:** handle test requests and results, save reports as PDF, manage inventory, report issues
- **Pharmacist:** give prescribed medicines, deliver orders, manage stock, prices and expiry dates, message patients and doctors
- **Accountant:** follow payments, decide refunds, set doctor fees, pay doctors, make invoices and reports
- **CEO:** see appointments, revenue, doctor ratings, user growth, issues, complaints and audit logs
- **IT Admin:** create accounts, reset passwords, turn accounts off, answer questions, set permissions, back up and restore data

## Try the whole story

1. Sign up as a patient. Use **Consult Now** to see a cardiologist, and pay the bill under **Payment**.
2. Log in as doctor `1001`. Open **Start an Appointment**, add notes, then prescribe under **Patients Seen**.
3. Log in as pharmacist `201` and give the medicines under **Take Order**.
4. Log in as the patient again and rate the doctor under **Completed Consultations**.
5. Log in as accountant `301` and CEO `401` to see the payment and the rating.

## How it works

- Data is saved in `.bin` files in the project folder with Java serialization. There is no database, so everyone uses the same computer.
- Passwords are stored as hashes.
- PDF and CSV files go to `exports/`, and backups go to `backup/`.
- Files named `*.bin.unreadable-...` are old data files the app could not read. They can be deleted.

## Folders

`src/main/java` and `src/main/resources` have the same structure:

```
mainpackage/telemedicineapp
├── Ashik
│   ├── CEO
│   └── ITAdmin
├── Imtia
│   ├── Patient
│   └── Pharmacist
├── SahParan
│   ├── Doctor
│   └── LabTechnician
├── Tasfia
│   ├── Accountant
│   └── GuestUser
└── telemedicineapp      start, login, accounts and shared helpers
```

Full pages are 1000 x 650. Screens inside a dashboard are 770 x 650.

## Team

[shah-07](https://github.com/shah-07), [Imtia66](https://github.com/Imtia66), [ashik-tac](https://github.com/ashik-tac), [sabiha-tasfia](https://github.com/sabiha-tasfia)

This is a study project with made-up data. Do not use it for real patients.
