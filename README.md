# WeColab

WeColab is a collaborative Kanban-style task management application. It pairs a React and Vite frontend with a Java and Spring Boot REST API backed by PostgreSQL.

## Features

- Create, list, and delete boards
- Add cards to a board and move cards between boards
- Persist boards, lists, cards, and users with Spring Data JPA and PostgreSQL
- Validate API request payloads
- Configure database, server port, and CORS settings through environment variables
- Protect API routes with Spring Security's stateless JWT filter and database-backed user lookup

## Technology

**Backend:** Java 21, Spring Boot, Spring Web, Spring Security, Spring Data JPA, Hibernate, PostgreSQL, Maven

**Frontend:** React, Vite, JavaScript, CSS

## Repository layout

```text
WeColab/
+-- WeColab/                 # Spring Boot API
|   `-- src/main/java/...    # Controllers, services, entities, repositories, security
`-- frontend/                # React application
    `-- src/                 # UI, components, and API client
```

## Prerequisites

- Java 21
- Node.js and npm
- PostgreSQL, with a database created for the application (default: `wecolab`)

## Run locally (Windows PowerShell)

### 1. Start the backend

Open PowerShell and set the database connection and a Base64 encoded JWT key for that session. The key below is generated randomly and is 256 bits long.

```powershell
cd C:\SpringBoot\WeColab\WeColab

$env:DB_URL = "jdbc:postgresql://localhost:5432/wecolab"
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "your-local-postgres-password"

$jwtBytes = New-Object byte[] 32
[System.Security.Cryptography.RandomNumberGenerator]::Fill($jwtBytes)
$env:JWT_SECRET = [Convert]::ToBase64String($jwtBytes)

.\mvnw.cmd spring-boot:run
```

The API listens on `http://localhost:8080` by default. Keep this PowerShell window open while using the app.

### 2. Start the frontend

Open a second PowerShell window:

```powershell
cd C:\SpringBoot\WeColab\frontend
npm install
npm run dev
```

Vite prints the local frontend URL, usually `http://localhost:5173`. The API base URL defaults to `http://localhost:8080/api`; set `VITE_API_BASE_URL` if your backend uses a different address.

## API endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/boards` | List boards and their cards |
| `POST` | `/api/boards` | Create a board (`title`, optional `color`, `description`) |
| `DELETE` | `/api/boards/{id}` | Delete a board |
| `POST` | `/api/boards/{boardId}/tasks` | Add a card (`title`) to a board |
| `PATCH` | `/api/tasks/{taskId}/move` | Move a card (`toBoardId`) to another board |

## Configuration

The backend reads these environment variables:

| Variable | Purpose | Default |
| --- | --- | --- |
| `DB_URL` | PostgreSQL JDBC URL | `jdbc:postgresql://localhost:5432/wecolab` |
| `DB_USERNAME` | Database username | `postgres` |
| `DB_PASSWORD` | Database password | `1234` |
| `PORT` | HTTP server port | `8080` |
| `CORS_ALLOWED_ORIGINS` | Comma-separated allowed browser origins | `http://localhost:5173` |
| `JWT_SECRET` | Base64 encoded signing key (at least 256 bits) | Required |

The frontend can optionally set `VITE_API_BASE_URL` to the API root, including `/api`.

## Security status

JWT request filtering and database-backed `UserDetailsService` are configured, and API routes other than `/api/auth/**` require authentication. The authentication controller is currently a placeholder, so login and registration endpoints and frontend token handling still need to be implemented before the protected board features can be used end to end.

## Build

Build the backend without running tests:

```powershell
cd C:\SpringBoot\WeColab\WeColab
.\mvnw.cmd -DskipTests package
```

Build the frontend:

```powershell
cd C:\SpringBoot\WeColab\frontend
npm run build
```
