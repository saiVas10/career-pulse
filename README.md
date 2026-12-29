# CareerPulse

A Spring Boot job vacancy tracker starter for Bangalore and Hyderabad.

## Requirements
- Java 17+
- Maven 3.9+

## Run locally
```bash
mvn spring-boot:run
```

Open http://localhost:8080. The dashboard polls the backend every five seconds. The included listings are demo data; live company vacancy integrations are not configured yet.

## API
- `GET /api/jobs`
- `GET /api/jobs/stats`

## Next steps
Add permitted company career-site or job-board API integrations, configure source polling, and store credentials in environment variables rather than committing secrets.