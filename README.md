# Campus Equipment Lending

Spring Boot 3 / Java 17 REST API for persistent campus desk profiles and equipment listings. H2 stores data in `./data/campus-equipment-lending` relative to the app working directory.

## Run

Install JDK 17+ and Maven 3.9+, then run `mvn spring-boot:run`. The API listens on `http://localhost:8080`. H2 console is not enabled. Hibernate creates/updates schema on startup; stop the app to retain the H2 file across restarts. For a clean local reset, stop the app and remove `data/`.

## DTO and update decisions

Create and replace DTOs require the complete editable state. Generated IDs are never accepted from clients and remain unchanged on PUT/PATCH. PATCH applies non-null fields only; explicit JSON `null` is treated as omitted, so fields cannot be cleared with PATCH. Empty strings and empty tags are invalid. Listing DTOs expose `ownerId` and `ownerName`, never JPA entities. Tags are exact complete values, searched case-insensitively.

## Request checklist

Use `Content-Type: application/json`. Substitute IDs from create responses.

1. `POST /api/profiles` — `{"name":"Media Lab Lending Desk","email":"media-desk@example.test","equipmentSummary":"Camera and audio equipment","tags":["media"]}` (201)
2. `GET /api/profiles`; `GET /api/profiles/{id}`; `GET /api/profiles/search?tag=MEDIA` (200; arrays can be empty)
3. `PUT /api/profiles/{id}` — send all four editable fields. `PATCH /api/profiles/{id}` — `{"equipmentSummary":"Camera, audio, and lighting equipment"}`; other fields persist.
4. `POST /api/listings` — `{"assetName":"Camera CAM-014","description":"Mirrorless camera kit with battery and bag","tags":["camera"],"ownerId":1}` (201)
5. `GET /api/listings`; `GET /api/listings/{id}`; `GET /api/listings/search?tag=CAMERA`; `GET /api/listings/by-owner/{ownerId}`
6. `PUT /api/listings/{id}` with complete editable fields; PATCH with `{"description":"Updated description"}`; verify remaining values persist.
7. Error checks: malformed/blank required fields → 400; absent profile/listing or unknown owner lookup → 404; duplicate email (case insensitive) → 409; unknown search tag → 200 and `[]`.

Create a second listing with the owner ID, then verify it appears under both the tag search and owner lookup. Restart the app and repeat GET calls to verify persistence.

## Verification

The source includes the required entities, repositories, services, controllers, DTOs, and status mappings. Run `mvn test` or `mvn spring-boot:run` to compile/start and perform the checklist above. No live API verification has been recorded in this workspace.
