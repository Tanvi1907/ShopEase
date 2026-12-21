# ShopEase – E-commerce Application with DevOps Automation

ShopEase is a demo e-commerce application developed to practice DevOps tools and concepts. It includes a Spring Boot backend, MySQL database, frontend application, Docker containerization, and Jenkins-based CI automation.

## Tech Stack

- **Backend:** Java, Spring Boot
- **Frontend:** HTML, CSS, JavaScript
- **Database:** MySQL
- **Containerization:** Docker, Docker Compose
- **CI Automation:** Jenkins
- **Security Scanning:** Trivy
- **Version Control:** Git, GitHub
- **Operating System:** Ubuntu Linux

## Project Architecture

The application consists of three main components:

1. Frontend – User interface for the e-commerce application.
2. Backend – Spring Boot REST APIs for application logic.
3. Database – MySQL for storing products and orders.

Docker Compose is used to run the frontend, backend, and database containers together.

## DevOps Implementation

### 1. Docker
- Created a Dockerfile for the Spring Boot backend.
- Built Docker images using a multi-stage build.
- Used Docker Compose to manage multiple application containers.
- Configured container networking and persistent database storage.

### 2. Jenkins CI Pipeline
Created a Jenkins pipeline to automate:
- Backend build using Maven.
- Docker image creation.
- Trivy security scanning.

### 3. Trivy Security Scanning
- Integrated Trivy into the Jenkins pipeline.
- Scanned Docker images for HIGH and CRITICAL vulnerabilities.
- Configured the pipeline to fail when matching vulnerabilities are detected.

## Project Structure

```text
ShopEase/
├── app/
│   ├── backend/
│   └── frontend/
├── database/
│   └── init/
├── docs/
├── Jenkinsfile
└── docker-compose.yml
```

## What I Practiced

- Linux commands and system administration.
- Git and GitHub version control.
- Docker images, containers, volumes, and networks.
- Docker Compose multi-container applications.
- Jenkins CI pipeline automation.
- Docker image security scanning using Trivy.

## Project Status

**Current status:** Local application and CI automation implemented.

AWS ECR image publishing, EC2 deployment, Kubernetes orchestration, and integrated monitoring are not part of the completed implementation.

## Author

**Tanvi**

GitHub: https://github.com/Tanvi1907
