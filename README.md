# DevConnect - Lab 01 (Group B)

## Setup
Needs Java 17 or newer.

**PostgreSQL (default):** create database `devconnectB` owned by user `devconnect_b`, set the `DB_PASSWORD` environment variable, then run `./mvnw spring-boot:run` (Windows: `.\\mvnw spring-boot:run`).

**Without PostgreSQL (optional H2 profile):** `./mvnw spring-boot:run "-Dspring-boot.run.profiles=h2"`. Data is stored in `./data`.

## Endpoints
| Method | Developer | Project |
|---|---|---|
| POST (create) | /api/v1/developers | /api/v1/projects |
| GET (list) | /api/v1/developers | /api/v1/projects |
| GET (by ID) | /api/v1/developers/{id} | /api/v1/projects/{id} |
| PUT | /api/v1/developers/{id} | /api/v1/projects/{id} |
| PATCH | /api/v1/developers/{id} | /api/v1/projects/{id} |
| GET (skill) | /api/v1/developers/search?skill= | /api/v1/projects/search?skill= |
| GET (by developer) | | /api/v1/projects/developer/{developerId} |

## Fields
**Developer request (POST, PUT):** name, email, phoneNumber (10-15 digits), bio, yearsOfExperience (0-60) are required. city, gitHubUrl, linkedInUrl, skills (list of names) are optional. POST and PUT share one DTO because the contract is the same; PUT clears omitted optional fields.

**Developer response:** id, name, email, phoneNumber, city, bio, yearsOfExperience, githubUrl, linkedinUrl, skills, createdAt, updatedAt.

**Project request (POST, PUT):** title, description, status (OPEN, IN_PROGRESS, COMPLETED, CANCELLED), ownerId. All required.

**Project response:** id, title, description, status, ownerId, ownerName, createdAt, updatedAt.

**PATCH:** omitted or null fields stay unchanged. An empty skills list removes all skills; an empty URL clears it.

## Behaviour
- Status codes: 201 created, 200 success, 400 invalid input, 404 not found, 409 duplicate.
- Duplicates: developer email, phone, GitHub URL and LinkedIn URL; project title per owner.
- Projects have no skills of their own, so project skill search matches the owner's or members' skills.
- Projects by developer includes owned and joined projects.
- A new skill is saved with category "General".

## Checks
Requests are in `DevConnect.postman_collection.json`.

**Status: the code has not yet been compiled or run.** Update this after testing:
- [ ] Application starts
- [ ] Create, list, get, PUT, PATCH for both modules
- [ ] Skill search (match and no match) and projects by developer
- [ ] Unknown ID and duplicate cases
- [ ] Data survives a restart
