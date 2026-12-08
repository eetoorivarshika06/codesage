# CodeSage

AI code-review assistant for GitHub pull requests. Phase 1 is the skeleton: a Spring Boot API, a React app, and the PostgreSQL schema (including pgvector) on Neon.

## Layout

- `backend` — Java 21, Spring Boot 3, Maven, Flyway, JPA
- `frontend` — React, Vite, TypeScript, Tailwind, React Router

## Prerequisites (Windows)

1. Install [Eclipse Temurin 21](https://adoptium.net/temurin/releases/?version=21&os=windows).
2. Set `JAVA_HOME` to that JDK (for example `C:\Program Files\Eclipse Adoptium\jdk-21...`) and open a new terminal.
3. Confirm with `java -version`. It should say 21.
4. Node.js is required for the frontend (`node -v`).

Docker is not used in this phase.

## Configure Neon

1. Copy the example file from the repository root:

   ```powershell
   cd C:\Users\home\OneDrive\Desktop\codesage
   Copy-Item .env.example .env
   ```

2. In Neon, open the project and choose **Connect**. Pick the **direct** host, not the host whose name contains `-pooler`.
3. Edit `.env`:
   - `DB_URL` — `jdbc:postgresql://HOST/DATABASE?sslmode=require`
   - `DB_USERNAME` — the user from the Neon URI
   - `DB_PASSWORD` — the password from the Neon URI

Leave `GITHUB_TOKEN`, `GITHUB_WEBHOOK_SECRET`, and `GEMINI_API_KEY` empty until those phases.

## Run the backend

```powershell
cd C:\Users\home\OneDrive\Desktop\codesage\backend
.\mvnw.cmd spring-boot:run
```

The first run downloads Maven and the dependencies. Flyway then applies `V1__init_schema.sql` to Neon. When the log says the application started, check:

```powershell
Invoke-RestMethod http://localhost:8080/api/health
```

A healthy response is `status` UP and `database` UP.

Run the unit test (no database required):

```powershell
.\mvnw.cmd test
```

## Check the tables in the Neon SQL Editor

```sql
SELECT extname FROM pg_extension WHERE extname = 'vector';

SELECT table_name
FROM information_schema.tables
WHERE table_schema = 'public'
ORDER BY table_name;
```

You should see `vector` plus `repositories`, `code_chunks`, `reviews`, `review_comments`, and `flyway_schema_history`.

## Run the frontend

```powershell
cd C:\Users\home\OneDrive\Desktop\codesage\frontend
npm install
npm run dev
```

Open the URL Vite prints (usually http://localhost:5173). The page is a placeholder. It does not call the API yet.
