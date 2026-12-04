# KingsHCut — Dual-Role Salon Booking Desktop Application

A **JavaFX & MySQL** desktop application for barbershop and salon service reservations, built for the *Business Application Development (BAD) Lab* final project at BINUS University. **KingsHCut** supports role-based workflows for both **Customers** and **Administrators**.

> **Full Project Documentation:** [KingsHCut-Documentation.pdf](docs/KingsHCut-Documentation.pdf)

---

## Key Features

### Authentication & Validation
- **Login & Registration** (`LoginPage`, `RegisterPage`) with strict field validation (empty-field checks, username length rules, `@gmail.com` email validation, password rules, and role-based redirection).

### Customer Role (`userBar`)
- **Reserve Services** (`ReserveServicePage`) — Browse salon services across categories (*Haircut*, *Hair Perming*, *Hair Coloring*, *Hair Treatment*, *Hair Tattoo*), view prices and durations, and create bookings.
- **Reservation History** (`ReservationHistoryPage`) — Track past and upcoming reservations.

### Admin Role (`adminBar`)
- **Service Management (CRUD)** (`ServiceManagementPage`) — Add, update, and delete salon services, categories, pricing, and service durations.
- **Reservation Management** (`ReservationManagementPage`) — Monitor, update, and manage customer reservations.

---

## Tech Stack

| Layer | Technology |
| --- | --- |
| Language & UI | Java (JavaFX) |
| Database | MySQL / MariaDB (`kingshcut.sql`) |
| Architecture | Role-based MVC (`main`, `userBar`, `adminBar`, `model`, `util`) |
| IDE | Eclipse |

---

## Repository Structure

```text
.
├── docs/
│   └── KingsHCut-Documentation.pdf       # Full UI walkthrough & validation documentation
├── kingshcut.sql                         # MySQL database schema & seed data
├── ProjectAkhirLabBAD/
│   └── src/
│       ├── main/                         # Main, LoginPage, RegisterPage
│       ├── userBar/                      # Customer navigation, ReserveServicePage, ReservationHistoryPage
│       ├── adminBar/                     # Admin navigation, ServiceManagementPage, ReservationManagementPage
│       ├── model/                        # User, Service, Reservation
│       └── util/                         # ConnectSQL.java (MySQL JDBC helper)
└── Penjelasan terkait KingsHCut.docx
```

---

## Database Schema Overview

Defined in `kingshcut.sql` (database: `kingshcut`):
- `msuser` — Customer and Admin accounts (`UserID`, `Username`, `UserPassword`, `UserEmail`, `UserRole`, `UserGender`, `UserPhoneNumber`).
- `msservicetype` — Service categories (`ServiceTypeID`, `ServiceTypeName`).
- `msservice` — Salon service catalog (`ServiceID`, `ServiceTypeID`, `ServiceName`, `ServicePrice`, `ServiceDuration`).
- `reservationheader` & `reservationdetail` — Customer reservation headers and line-item service details.

---

## Running Locally

1. Start a local MySQL/MariaDB server (e.g., via XAMPP) and create a database named `kingshcut`.
2. Import `kingshcut.sql`.
3. Open `ProjectAkhirLabBAD` in Eclipse, configure the JavaFX SDK and MySQL Connector/J, and run `main.Main`.

---

## Author & Team

- **Kevin Gunawan** — School of Information Systems, BINUS University (BAD Lab — BB11, Group A, 2024)
