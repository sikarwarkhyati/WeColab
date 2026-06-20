# WeColab

A collaborative Kanban-style board app for organizing tasks across boards, with drag-and-drop support. Built with a Spring Boot REST API backend and a React frontend.

## Tech Stack

**Backend**
- Java 21
- Spring Boot 4.1.0 (Spring Web, Spring Data JPA, Spring Validation)
- PostgreSQL (via Spring Data JPA / Hibernate)
- Lombok
- Maven (with included Maven Wrapper)

**Frontend**
- React 19
- Vite 8
- ESLint

**Deployment**
- Docker (multi-stage build, `eclipse-temurin` JDK/JRE images)
- Render (backend), with DB credentials and CORS origins injected via environment variables

## Project Structure

```
WeColab/
├── WeColab/                # Spring Boot backend
│   └── src/main/java/com/backend/WeColab/
│       ├── controller/      # REST endpoints (BoardController, TaskController)
│       ├── service/         # Business logic (BoardService, TaskService)
│       ├── repository/      # Spring Data JPA repositories
│       ├── entity/          # JPA entities (Board, BoardColumn, BoardMember, Task, User)
│       ├── dto/              # Request/response DTOs
│       └── config/           # CorsConfig
└── frontend/                # React (Vite) frontend
    └── src/
        ├── components/       # NewBoard, BoardCard, DeleteBoard
        ├── api.js             # API client (fetch wrapper)
        └── App.jsx            # Main app / board layout
```

## Features

- Create, list, and delete boards
- Add tasks to a board
- Drag-and-drop tasks between boards, with optimistic UI updates and rollback on failure
- CORS configured for the frontend dev/prod origins

## Getting Started

### Prerequisites
- Java 21
- Node.js
- PostgreSQL database

### Backend
```bash
cd WeColab
./mvnw spring-boot:run
```
Configuration (`src/main/resources/application.properties`) reads `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `PORT`, and `CORS_ALLOWED_ORIGINS` from the environment, falling back to local defaults (`jdbc:postgresql://localhost:5432/wecolab`, port `8080`).

### Frontend
```bash
cd frontend
npm install
npm run dev
```
Set `VITE_API_BASE_URL` in `frontend/.env` to point at the backend API (defaults to `http://localhost:8080/api`).

## API Endpoints

| Method | Path | Description |
| --- | --- | --- |
| GET | `/api/boards` | List all boards |
| POST | `/api/boards` | Create a board |
| DELETE | `/api/boards/{id}` | Delete a board |
| POST | `/api/boards/{boardId}/tasks` | Add a task to a board |
| PATCH | `/api/tasks/{taskId}/move` | Move a task to another board |

## Docker

A multi-stage `Dockerfile` builds and runs the backend:
```bash
cd WeColab
docker build -t wecolab-backend .
docker run -p 8080:8080 wecolab-backend
```
