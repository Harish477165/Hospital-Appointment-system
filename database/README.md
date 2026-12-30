# Database setup

1. Open MySQL Workbench or the MySQL command line.
2. Run `hospital_db.sql`.
3. Open `backend/src/main/resources/application.properties`.
4. Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.
5. Start the Spring Boot backend. JPA creates the patient and appointment tables
   and maps the doctor table to the entity definition.

The starter doctor records are inserted by the SQL script. Do not run the INSERT
statements repeatedly unless you want to add more demo doctors.
