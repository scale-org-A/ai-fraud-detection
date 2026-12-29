# AI-Powered Fraud Detection Microservice (Monorepo)

End-to-end, production-style project combining **Java + Spring Boot**, **Python ML**, **Kafka**, and **PostgreSQL**.
- Java API consumes Kafka transactions, calls Python model for fraud scoring, persists results to Postgres, and exposes REST endpoints.
- Python service offers **/predict** and **/retrain** endpoints; includes offline training script.
- Kafka producer simulates streaming transactions.
- Docker Compose brings up **Zookeeper, Kafka, Postgres, Python model, Java API, and Producer**.

> **Stack:** Java 17, Spring Boot 3, Python 3.10, Flask, scikit-learn, Kafka, PostgreSQL, Docker

## Quick Start (Local, dev)
```bash
# 1) Build Java service (optional; compose will build too)
./mvnw -f services/java-api/pom.xml -q -DskipTests package

# 2) Start everything
docker compose up --build

# 3) Try API (in another terminal)
curl http://localhost:8080/api/health
curl -X POST http://localhost:8080/api/score \
  -H "Content-Type: application/json" \
  -d '{"amount": 129.99, "merchant":"AMZ","device_id":"d42","ip":"10.0.0.5","lat":38.9,"lon":-77.04,"ts": 1700000000}'
```

The Python model is exposed at `http://localhost:5000`, the Java API at `http://localhost:8080`, Postgres at `localhost:5432` (user: `app`, pass: `app`, db: `frauddb`).

## Services
- **services/java-api** — Spring Boot REST API + Kafka consumer, calls Python model, writes to Postgres
- **services/python-model** — Flask model server + training
- **services/producer** — Python transaction simulator → Kafka
- **db/init.sql** — schema for results

## Kafka Topics
- `transactions` — inbound transactions (produced by simulator)
- `scored-transactions` — (optional) for downstream; not used by default

## Environment
- Java 17, Maven, Docker, Docker Compose

## Notes
- Initial model is a simple Logistic Regression trained on generated features. Replace `train.py` with your real dataset pipeline (e.g., Kaggle credit card fraud).
- For AWS deployment, see `deploy/notes-aws.md`.
