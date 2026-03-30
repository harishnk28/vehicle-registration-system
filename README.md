# Vehicle Registration System

A Java-based prototype for vehicle registration, licensing, and finance management.

## Features
- User login/signup
- Vehicle registration and verification
- Licensing based on age
- Examination eligibility
- Finance pooling and decision making
- Permit issuance

## Build and Run
```bash
mvn clean package
java -jar target/vehicle-registration-system-1.0.0.jar
```

## Testing
```bash
mvn test
```

## Deployment
Using Docker:
```bash
docker build -t vehicle-reg .
docker run -p 8080:8080 vehicle-reg
```

Deploy to AWS ECS:
1. Push image to ECR
2. Create ECS cluster, task definition, service

## Monitoring
Use Prometheus for metrics collection and Grafana for dashboards.

## Git Branching
- `master`: Production
- `develop`: Integration
- `feature/*`: Features
- `release/*`: Releases
- `hotfix/*`: Fixes

## Versioning
Semantic versioning: v1.0.0, v1.1.0, etc.