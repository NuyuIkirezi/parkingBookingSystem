# Parking Booking System (Spring Boot)

## Overview
This project demonstrates a Spring Boot REST API with PostgreSQL, showcasing required database relationships and API functionality. The location hierarchy is:

**Province ? District ? Sector ? Village**

Bookings are registered against **Village**, and a **Village must belong to a Sector**, which belongs to a **District**, which belongs to a **Province**.

## Tech Stack
- Java 21
- Spring Boot 4
- Spring Data JPA
- PostgreSQL
- Springdoc OpenAPI (Swagger UI)

## How To Run
1. Ensure PostgreSQL is running and a database exists:
   - Database: `parking_system`
2. Update credentials in `src/main/resources/application.properties` if needed.
3. Build and run:

```bash
mvn clean install
mvn spring-boot:run
```

The API runs on **http://localhost:8081**.

## Swagger / OpenAPI
Swagger UI is available at:
- `http://localhost:8081/swagger-ui/index.html`

OpenAPI JSON:
- `http://localhost:8081/v3/api-docs`

## ERD (Logical)
```
Province (1) ----< District (many) ----< Sector (many) ----< Village (many)
Province (1) ----< User (many)
User (1) ----- (1) UserProfile
User (many) ---< user_roles >--- (many) Role
Vehicle (1) ----< Booking (many) >---- (1) Village
```

## Relationship Explanations
1. **One-to-Many (Province ? District)**
   - `Province` has many `District` records.
   - `District` has a foreign key `province_id`.

2. **One-to-Many (District ? Sector)**
   - `District` has many `Sector` records.
   - `Sector` has a foreign key `district_id`.

3. **One-to-Many (Sector ? Village)**
   - `Sector` has many `Village` records.
   - `Village` has a foreign key `sector_id`.

4. **One-to-Many (Province ? User)**
   - `Province` has many `User` records.
   - `User` has a foreign key `province_id`.

5. **One-to-One (User ? UserProfile)**
   - Each `User` has exactly one `UserProfile` (phone, address).
   - `UserProfile` holds a unique `user_id` foreign key.

6. **Many-to-Many (User ? Role)**
   - Implemented via join table `user_roles`.
   - A user can have many roles; a role can be assigned to many users.

7. **Booking Relationship**
   - `Booking` references `Vehicle` and `Village`.
   - Each booking is for one vehicle in one village during a time range.

## Required Functionalities (Rubric Mapping)
1. **ERD with = 5 tables**
   - Tables include `provinces`, `districts`, `sectors`, `villages`, `users`, `user_profiles`, `roles`, `user_roles`, `vehicles`, `bookings`.

2. **Saving Location**
   - Location data is saved through hierarchy endpoints:
     - `POST /api/v1/locations/provinces`
     - `POST /api/v1/locations/provinces/{provinceId}/districts`
     - `POST /api/v1/locations/districts/{districtId}/sectors`
     - `POST /api/v1/locations/sectors/{sectorId}/villages`
   - Each level uses a foreign key to ensure proper linkage.

3. **Sorting & Pagination**
   - Implemented on `GET /api/v1/users` using `Pageable`.
   - Example:
     - `/api/v1/users?page=0&size=5&sort=fullName,asc`
   - This improves performance by returning manageable data chunks.

4. **Many-to-Many**
   - `User` ? `Role` via `user_roles` join table.

5. **One-to-Many**
   - `Province` ? `District`, `District` ? `Sector`, `Sector` ? `Village`.

6. **One-to-One**
   - `User` ? `UserProfile`.

7. **existsBy()**
   - Examples:
     - `ProvinceRepository.existsByCodeIgnoreCase`
     - `UserRepository.existsByEmailIgnoreCase`

8. **Retrieve Users By Province (Code or Name)**
   - Endpoint: `GET /api/v1/users`
   - Query parameters:
     - `provinceCode=KG`
     - `provinceName=Kigali City`
   - Repository methods:
     - `findByProvince_CodeIgnoreCase`
     - `findByProvince_NameIgnoreCase`

## API Endpoints (Summary)
### Location
- `GET /api/v1/locations/hierarchy`
- `POST /api/v1/locations/provinces`
- `POST /api/v1/locations/provinces/{provinceId}/districts`
- `POST /api/v1/locations/districts/{districtId}/sectors`
- `POST /api/v1/locations/sectors/{sectorId}/villages`

### CRUD
- `GET /api/v1/provinces`
- `GET /api/v1/districts`
- `GET /api/v1/sectors`
- `GET /api/v1/villages`
- `GET /api/v1/vehicles`
- `GET /api/v1/bookings`
- `GET /api/v1/users` (pagination + sorting + province filter)
- `GET /api/v1/roles`
- `GET /api/v1/user-profiles`

## Sample Postman Requests
Create Province:
```json
{ "name": "Northern Province", "code": "NP" }
```

Create District:
```json
{ "name": "Musanze", "province": { "id": 1 } }
```

Create User:
```json
{ "fullName": "Jean Doe", "email": "jean@example.com", "province": { "id": 1 }, "roles": [{"id": 2}] }
```

Create User Profile:
```json
{ "phone": "+250788000999", "address": "Musanze Town", "user": { "id": 1 } }
```

Create Booking:
```json
{ "vehicle": { "id": 1 }, "village": { "id": 2 }, "startTime": "2026-03-12T14:00:00", "endTime": "2026-03-12T16:00:00" }
```

## Notes
- The seed data is loaded from `src/main/resources/data.sql`.
- If ports conflict, update `server.port` in `application.properties`.
