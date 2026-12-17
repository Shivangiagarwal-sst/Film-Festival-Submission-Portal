# Film Festival Submission Portal — Lab 02

Spring Boot REST API for filmmaker profiles and film entries. This implementation covers the Lab 02 brief: two persisted modules, DTO-based CRUD APIs, tag searches, and listings by owner.

## Technology
Java 17, Spring Boot 3.4.5, Spring Web, Spring Data JPA/Hibernate, PostgreSQL, Maven, Jakarta Bean Validation.

## Base package
`edu.sst.filmfestivalsubmissionportal`

## Domain model
- **FilmmakerProfile**: generated ID, name, unique contact email, bio, and genre tags.
- **FilmEntry**: generated ID, title, synopsis, genre/format tags, and required owner profile. One profile can own multiple entries.
- Tags are persisted as JPA element collections. FilmEntry owner is a JPA `ManyToOne` relationship.

Each resource has an entity, repository, service, REST controller, and separate CreateRequest, ReplaceRequest, PatchRequest, and Response DTOs. Controllers accept request DTOs and return response DTOs; entities are not exposed through the API.

## PostgreSQL setup
Create a database named `film_festival_portal`. Configure your local credentials using environment variables:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/film_festival_portal
export DB_USERNAME=your_postgres_username
export DB_PASSWORD=your_postgres_password
```

Defaults in `application.properties` are local development defaults; change them or set the environment variables for your machine.

## Run and test
```bash
mvn spring-boot:run
mvn clean test
```
If you have Maven Wrapper available, use `./mvnw spring-boot:run` and `./mvnw clean test`.

## API endpoints

### Filmmaker profiles (`/api/profiles`)
| HTTP | Endpoint | Method / purpose |
|---|---|---|
| POST | `/api/profiles` | `create` — create profile (201) |
| GET | `/api/profiles` | `findAll` |
| GET | `/api/profiles/{id}` | `findById` |
| PUT | `/api/profiles/{id}` | `replace` — full replacement |
| PATCH | `/api/profiles/{id}` | `patch` — partial update |
| GET | `/api/profiles/search?tag=documentary` | `searchByTag` |

### Film entries (`/api/listings`)
| HTTP | Endpoint | Method / purpose |
|---|---|---|
| POST | `/api/listings` | `create` — create listing (201) |
| GET | `/api/listings` | `findAll` |
| GET | `/api/listings/{id}` | `findById` |
| PUT | `/api/listings/{id}` | `replace` — full replacement |
| PATCH | `/api/listings/{id}` | `patch` — partial update |
| GET | `/api/listings/search?tag=short-film` | `searchByTag` |
| GET | `/api/listings/by-owner/{ownerId}` | `findByOwnerId` |

Successful reads and updates return 200. Lists/searches with no results return an empty JSON array. Tag search matches a complete tag case-insensitively and returns distinct records.

## Sample workflow / request bodies

Create filmmaker Mira Sen:
```http
POST /api/profiles
Content-Type: application/json
```
```json
{"name":"Mira Sen","email":"mira@example.test","bio":"Independent documentary filmmaker","tags":["documentary"]}
```

Create Night Market under the profile ID returned above:
```http
POST /api/listings
Content-Type: application/json
```
```json
{"title":"Night Market","synopsis":"Short documentary about an evening market","tags":["short-film"],"ownerId":1}
```

Then try:
```http
GET /api/profiles/search?tag=DOCUMENTARY
GET /api/listings/search?tag=SHORT-FILM
GET /api/listings/by-owner/1
GET /api/profiles/1
GET /api/listings/1
```

## DTO and update decisions
- Create DTOs accept editable data but not generated IDs.
- PUT requires the full editable resource data and preserves the existing generated ID.
- PATCH updates supplied non-null fields only. Omitted or explicit `null` values are treated as unchanged. An empty `tags` array clears the tags. A supplied blank name/title/email/synopsis is rejected with 400.
- Response DTOs contain the resource ID and API fields. Film entry responses include owner ID and owner name rather than exposing the JPA owner object.

## Validation and errors
- `201 Created`: successful create.
- `200 OK`: successful read or update.
- `400 Bad Request`: invalid request data or blank tag search.
- `404 Not Found`: missing profile/listing or unknown owner.
- `409 Conflict`: duplicate filmmaker contact email.
- Empty list/search result: `200 OK` with `[]`.

## Lab 02 verification checklist
- [ ] Create/list/get both resource types.
- [ ] PUT and PATCH both types; verify PATCH preserves omitted fields.
- [ ] Search tags with mixed case and ensure complete-tag matching.
- [ ] Search with no matches and receive `[]`.
- [ ] Check invalid input, missing resource, and duplicate email.
- [ ] Look up listings for an existing owner and an unknown owner.
- [ ] Restart application and confirm data persists.

## API request checklist
The sample requests above and endpoint tables form a Postman-equivalent request checklist. Execute the workflow in order: create profile, create listing using returned profile ID, read/list both resources, search tags, patch one field, and query listings by owner.
