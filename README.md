# Course TA Registration

Faculty sign in with Google, pick a course they teach and a student, and register that student as the course's TA.
An admin (different Gmail) sees and can remove every TA allocation.

**Stack:** MySQL 8 · Java 21 + Spring Boot 3 (Web, JPA, Security, OAuth2 Client, Validation) · React 18 + Vite

```
esd-ta-project/
  database/   create_tables.sql, alter_tables.sql, insert_data.sql   (run in this order)
  backend/    Spring Boot (Maven) - open this folder in IntelliJ
  frontend/   React (Vite)       - open this folder in VS Code
  docs/       class-diagram.mmd  (paste into mermaid.live for the Database Design PDF)
```

## Setup checklist (do in order)

### 1. Database
1. Make sure MySQL 8 is running.
2. **Edit `database/insert_data.sql`**: replace `your.faculty.account@gmail.com` with the Gmail you will log in with as faculty.
3. In MySQL Workbench run, in order: `create_tables.sql` -> `alter_tables.sql` -> `insert_data.sql`
   (File > Open SQL Script > lightning-bolt icon).
4. Check: `SELECT * FROM course_ta;` returns 3 rows.

### 2. Google OAuth credentials
1. https://console.cloud.google.com -> New Project `esd-ta-project`.
2. **Google Auth Platform** -> Get started -> App name `Course TA Registration`, Audience **External**.
3. **Audience -> Test users**: add every Gmail you will use (faculty, admin, plus one unregistered Gmail for the demo).
4. **Clients -> Create client**: Web application, name `ta-backend`,
   Authorized redirect URI exactly: `http://localhost:8080/login/oauth2/code/google`
5. Copy the Client ID and Client secret.

### 3. Backend
1. Open `src/main/resources/application.properties` and fill in the four values:
   - `spring.datasource.password` - your MySQL root password
   - `...registration.google.client-id` and `...client-secret` - from step 2
   - `app.admin-emails` - the admin Gmail (comma-separate for several)
2. Open the `backend` folder in IntelliJ (File > Open), wait for Maven to download dependencies, make sure the SDK is JDK 21.
3. Run `TaApplication.java`. The console ends with `Tomcat started on port 8080`.
   - Needs Maven? IntelliJ bundles it. From a terminal you can also use `mvn spring-boot:run` if Maven is installed.

### 4. Frontend
```
cd frontend
npm install
npm run dev
```
Open **http://localhost:5173** (always `localhost`, never `127.0.0.1`).

Start order every time: MySQL -> backend -> `npm run dev`.

## The 7 business rules (all in `TaService.registerTa` / `removeTaAsFaculty`)
| # | Rule | Status |
|---|------|--------|
| 1 | Course and student must be chosen | 400 |
| 2 | Course and student must exist | 404 |
| 3 | Faculty must teach that course | 403 |
| 4 | Student not already TA of that course | 409 |
| 5 | Student enrolled in the course can't be its TA | 400 |
| 6 | Student can TA at most 2 courses (`MAX_COURSES_PER_TA`) | 400 |
| 7 | Faculty can remove only TAs of their own courses | 403 |

## API
| Method | URL | Role | Returns |
|---|---|---|---|
| GET | /api/me | any logged in | email, name, role |
| GET | /api/faculty/courses | USER | courses this faculty teaches |
| GET | /api/faculty/students | USER | all students |
| GET | /api/faculty/tas | USER | TAs of this faculty's courses |
| POST | /api/faculty/tas | USER | 201 + new TA. Body `{"courseId":1,"studentId":2}` |
| DELETE | /api/faculty/tas/{id} | USER | 204 |
| GET | /api/admin/tas | ADMIN | every TA allocation |
| DELETE | /api/admin/tas/{id} | ADMIN | 204 |
| POST | /api/logout | any | 200 |

