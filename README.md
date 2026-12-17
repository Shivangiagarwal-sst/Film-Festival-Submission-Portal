# Film Festival Submission Portal — Lab 02

Spring Boot REST API for filmmaker profiles and film entries. This implementation covers the Lab 02 brief: two persisted modules, DTO-based CRUD APIs, tag searches, and listings by owner.

## Technology

- Java 17
- Spring Boot 3.4.5
- Spring Web
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- Jakarta Bean Validation

## Base Package

`edu.sst.filmfestivalsubmissionportal`

## Domain Model

### FilmmakerProfile
- Generated ID
- Name
- Unique contact email
- Bio
- Genre tags

### FilmEntry
- Generated ID
- Title
- Synopsis
- Genre and format tags
- Required owner profile

One filmmaker profile can own multiple film entries.

Tags are persisted using JPA element collections. FilmEntry has a JPA `ManyToOne` relationship with FilmmakerProfile.

Each resource has an entity, repository, service, REST controller, and separate CreateRequest, ReplaceRequest, PatchRequest, and Response DTOs.

Controllers accept request DTOs and return response DTOs. Entities are not exposed directly through the API.

## PostgreSQL Setup

Create a PostgreSQL database named:

`film_festival_portal`

Configure your database connection using environment variables.

```bash
export DB_URL=jdbc:postgresql://localhost:5432/film_festival_portal
export DB_USERNAME=your_postgres_username
export DB_PASSWORD=your_postgres_password
```

Replace the username and password with your local PostgreSQL credentials.

The application uses the environment variables for database configuration. Make sure your database is running before starting the application.

## Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

The application runs on port `8080` by default.

## Run Tests

Using Maven:

```bash
mvn clean test
```

Using Maven Wrapper:

```bash
./mvnw clean test
```

## API Endpoints

### Filmmaker Profiles — `/api/profiles`

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/profiles` | Create profile (201) |
| GET | `/api/profiles` | Get all profiles |
| GET | `/api/profiles/{id}` | Get profile by ID |
| PUT | `/api/profiles/{id}` | Replace profile |
| PATCH | `/api/profiles/{id}` | Partially update profile |
| GET | `/api/profiles/search?tag=documentary` | Search profiles by tag |

### Film Entries — `/api/listings`

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/listings` | Create film entry (201) |
| GET | `/api/listings` | Get all film entries |
| GET | `/api/listings/{id}` | Get film entry by ID |
| PUT | `/api/listings/{id}` | Replace film entry |
| PATCH | `/api/listings/{id}` | Partially update film entry |
| GET | `/api/listings/search?tag=short-film` | Search film entries by tag |
| GET | `/api/listings/by-owner/{ownerId}` | Get entries by filmmaker ID |

Successful reads and updates return `200 OK`.

Searches and lists with no results return `200 OK` with an empty JSON array.

Tag search matches a complete tag case-insensitively and returns distinct records.

## Sample API Workflow

### 1. Create a Filmmaker Profile

**POST** `/api/profiles`

Content-Type: `application/json`

```json
{
  "name": "Mira Sen",
  "email": "mira@example.test",
  "bio": "Independent documentary filmmaker",
  "tags": ["documentary"]
}
```

The response returns the newly created profile and its generated ID.

### 2. Create a Film Entry

Use the profile ID returned from the previous request.

**POST** `/api/listings`

Content-Type: `application/json`

```json
{
  "title": "Night Market",
  "synopsis": "Short documentary about an evening market",
  "tags": ["short-film"],
  "ownerId": 1
}
```

### 3. Sample Read and Search Requests

```http
GET /api/profiles
GET /api/profiles/1
GET /api/profiles/search?tag=DOCUMENTARY

GET /api/listings
GET /api/listings/1
GET /api/listings/search?tag=SHORT-FILM
GET /api/listings/by-owner/1
```

## DTO and Update Decisions

- Create DTOs accept editable data but not generated IDs.
- PUT requires the full editable resource data and preserves the existing generated ID.
- PATCH updates supplied non-null fields only.
- Omitted or explicit `null` values are treated as unchanged.
- An empty `tags` array clears the tags.
- Blank name, title, email, or synopsis values are rejected with `400 Bad Request`.
- Response DTOs contain the resource ID and API fields.
- Film entry responses include owner ID and owner name rather than exposing the JPA owner object.

## Validation and Error Handling

| Status Code | Meaning |
|---|---|
| 201 Created | Successful resource creation |
| 200 OK | Successful read or update |
| 400 Bad Request | Invalid request data or blank tag search |
| 404 Not Found | Missing profile, listing, or unknown owner |
| 409 Conflict | Duplicate filmmaker contact email |

List and search requests with no matching records return `200 OK` with `[]`.

## Lab 02 Verification Checklist

- [ ] Create, list, and retrieve both resource types.
- [ ] PUT and PATCH both resource types.
- [ ] Verify PATCH preserves omitted fields.
- [ ] Search tags using mixed case and verify complete-tag matching.
- [ ] Search with no matches and verify the response is `[]`.
- [ ] Test invalid input.
- [ ] Test missing resource handling.
- [ ] Test duplicate email handling.
- [ ] Query listings for an existing owner and an unknown owner.
- [ ] Restart the application and confirm data persistence.

## API Request Checklist

The endpoint tables and sample requests provide a Postman-equivalent API request checklist.

Execute the workflow in order:

1. Create a filmmaker profile.
2. Create a film entry using the returned profile ID.
3. Read and list both resource types.
4. Search using tags.
5. Replace a resource using PUT.
6. Update selected fields using PATCH.
7. Query film entries by owner.
8. Verify validation and error responses.
