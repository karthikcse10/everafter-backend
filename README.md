# EverAfter backend (Java 25, Spring Boot 4, MySQL)

AUTHER
NAME    : s.karthik
CONTACT : 9159421460
EMAIL   : s.karthik10cse@gmail.com
SKILLS  : Java Full Stack Development Backend SpringBoot and MySQL



## Folders (src/main/java/com/everafter/backend)
config (Security, CORS), controller, service, repository, entity, dto


## Run
1. Start MySQL. Database `event_demo` is created if missing.
2. Set DB_PASSWORD (default: root).
3. `mvn clean spring-boot:run` (port 9090)

## React
Keep your current `src/services/ApiService.js` (BASE = '/api') and Vite proxy. API URLs are unchanged.

## Endpoints (/api)
- POST /admin/login, /vendors/login, /staff/login  {identifier, password}
- GET, POST /customers; GET /customers/{email}
- POST /customers/{email}/bookings; PUT, DELETE /customers/{email}/bookings/{id}
- GET, POST /vendors and /staff
- GET, POST /vendor-bookings, /staff-bookings, /inquiries; GET, PUT, DELETE on /{id}
- GET /admin/bookings (all bookings); POST /admin/bookings (book staff)
