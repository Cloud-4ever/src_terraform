# ShopEasy Full Stack Project

React + Vite frontend and Spring Boot backend for a simple e-commerce application.

## Project Structure

```text
web/
|- ecommerce-app-frontend/frontend      # React + Vite client
|- ecommerce-app-spring/api-server-spring # Spring Boot API server
```

## Tech Stack

- Frontend: React 18, Vite, React Router, Axios
- Backend: Spring Boot 3, Java 17, JDBC, Redis, JWT
- Database: H2 (local), MySQL (production)
- AWS integration: S3, DynamoDB, SQS, SNS

## Run Locally

### 1. Backend

```bash
cd ecommerce-app-spring/api-server-spring
./mvnw spring-boot:run
```

Default backend URL: `http://localhost:8080`

### 2. Frontend

```bash
cd ecommerce-app-frontend/frontend
npm install
npm run dev
```

Default frontend URL: `http://localhost:5173`

If needed, update the proxy target in `ecommerce-app-frontend/frontend/vite.config.js` to match the backend port.

## Main Features

- User signup and login with JWT auth
- Product list and product detail pages
- Review creation and listing
- Cart management
- Order creation and order history
- File upload API

## Notes

- Local backend uses an H2 file database.
- Production settings should be created from `application-prod.yml.example`.
- Build outputs and local dependency folders are excluded with `.gitignore`.

## Git Upload

After creating a remote repository on GitHub, run:

```bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin <YOUR_REPOSITORY_URL>
git push -u origin main
```
