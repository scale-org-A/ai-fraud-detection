# AWS Deployment Notes (High Level)

- **Kafka** ⇒ Use MSK (Managed Streaming for Apache Kafka) or Amazon Kinesis as alternative.
- **Java API** ⇒ Build Docker image and deploy to ECS Fargate or EKS. Store config in SSM Parameter Store.
- **Python Model** ⇒ Deploy as ECS service or AWS Lambda + API Gateway (pack model with container).
- **Postgres** ⇒ Use Amazon RDS for PostgreSQL.
- **CI/CD** ⇒ GitHub Actions → ECR push → ECS deploy (or use AWS CodePipeline).

Example steps:
1. Create ECR repos: `java-api`, `python-model`.
2. `docker build -t <acct>.dkr.ecr.../java-api:latest services/java-api`
3. Push images, update ECS task definitions, and roll out via service update.
