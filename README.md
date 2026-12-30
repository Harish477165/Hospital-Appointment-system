# Hospital Appointment System

A beginner-friendly web application with three main folders: `frontend`, `backend`, and `database`.

## Requirements
- Java 17 or newer
- Maven 3.8+
- MySQL 8+
- VS Code (or another editor)
- A browser

## 1. Configure the database
1. Start MySQL.
2. Run `database/hospital_db.sql` in MySQL Workbench.
3. Edit `backend/src/main/resources/application.properties` and set your MySQL password:
   `spring.datasource.password=YOUR_MYSQL_PASSWORD`

## 2. Run the backend
Open a terminal in the `backend` folder and run:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## 3. Run the frontend
Open the `frontend` folder in VS Code and use the Live Server extension to open `index.html`.
Alternatively, serve the frontend folder using any local static HTTP server. Do not open the HTML as a `file://` URL if your browser blocks API requests.

## 4. Use the website
1. Open Register and create a patient account.
2. Save the patient ID displayed after registration.
3. Login (optional for this demonstration; booking uses the patient ID).
4. Browse doctors and select Book appointment.
5. Choose a date and time and confirm.
6. Enter your patient ID under My appointments to view or cancel bookings.

## API overview
- `POST /api/patients/register`
- `POST /api/patients/login`
- `GET /api/patients/{id}`
- `GET /api/doctors`
- `GET /api/doctors/{id}`
- `POST /api/doctors` (admin/demo endpoint; no admin authentication)
- `PUT /api/doctors/{id}` (admin/demo endpoint; no admin authentication)
- `DELETE /api/doctors/{id}` (admin/demo endpoint; no admin authentication)
- `POST /api/appointments`
- `GET /api/appointments`
- `GET /api/appointments/patient/{patientId}`
- `PUT /api/appointments/{id}/cancel?patientId={patientId}`

## Important limitations
This is an educational starter project, not a production hospital system. Patient login is a basic demonstration and does not issue a secure session or JWT; appointment endpoints accept patient IDs and are not protected by authorization. Doctor-management endpoints are also not admin-protected. Before real deployment, add authentication/authorization, HTTPS, audit logging, stronger validation, privacy controls, backups, and proper medical-data security review. Never use real patient information in this demo.
