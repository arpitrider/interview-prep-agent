# Interview Prep Agent

LLM-powered mock interview coach. Runs structured interviews, analyzes responses, and generates FAANG-style follow-up questions.

## Features
- Mock interview sessions
- Response feedback + score rubric
- Question bank with role/level filters
- Session history

## Tech Stack
- Backend: Java + Spring Boot + LangChain4j
- Database: PostgreSQL (local) / AWS RDS (prod)
- UI: Streamlit

## API (MVP)
- `POST /api/sessions/mock`
  - Input: `role`, `level`, `answer`
  - Output: `feedback`, `score`, `nextQuestion`

## Quickstart
1. Set env vars:
   - `DATABASE_URL` (e.g. `jdbc:postgresql://localhost:5432/interviewprep`)
   - `DB_USER`
   - `DB_PASSWORD`
   - `LLM_API_KEY`
2. Run backend:
   - `./mvnw spring-boot:run`
3. Run UI:
   - `cd frontend && streamlit run app.py`

## Roadmap
- Question bank seeding
- Multi-turn interview flows
- Resume-aware personalization

## License
MIT
