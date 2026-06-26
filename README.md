# MMLS (TraceRAM)

> AI-powered Memory Module Lifecycle Management System

MMLS는 메모리 모듈(RAM)의 생산, TEST, 품질 분석 및 개선 활동을 통합 관리하는 Manufacturing DX 플랫폼입니다.

본 프로젝트는 실제 반도체 메모리 모듈 생산 공정을 분석하여 설계한 포트폴리오 프로젝트이며, LOT 기반 Traceability와 AI 기반 품질 분석 기능을 제공합니다.

---

# Project Goal

기존 제조 현장에서는 생산 이력과 품질 데이터가 여러 시스템 또는 엑셀 파일로 분산 관리되는 경우가 많습니다.

MMLS는 이러한 문제를 해결하기 위해 생산 데이터를 통합 관리하고, LOT 단위의 추적(Traceability)과 품질 분석을 지원하는 시스템을 목표로 합니다.

---

# Key Features

- Product Management
- Production LOT Management
- Module Traceability
- SMT Process Management
- TEST Result Management
- Quality Dashboard
- AI Quality Analysis
- Improvement Management

---

# Tech Stack

## Backend

- Java 21
- Spring Boot 3
- Spring Data JPA
- Spring Security
- Validation
- Swagger
- H2 Database

## Frontend

- React
- TypeScript
- Vite
- Axios
- React Router

---

# Project Structure

```
backend/

frontend/

docs/

images/
```

## Backend Setup

```bash
cd backend
gradle bootRun
```

- Backend: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

H2 JDBC URL:

```text
jdbc:h2:mem:traceram
```

## Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

- Frontend: http://127.0.0.1:5173

---

# Documents

| Document | Description |
|----------|-------------|
| 03_Domain_Model.md | Domain Model |
| 04_ERD.md | ERD Design |
| 05_API_Overview.md | REST API Design |

---

# Core Domain

```
Product

↓

Production LOT

↓

Module

↓

Test Result

↓

Quality Report

↓

Improvement Action
```

---

# Dashboard

Dashboard에서는 다음 정보를 실시간으로 조회할 수 있습니다.

- 오늘 생산량
- 오늘 수율
- 현재 불량률
- 진행 중인 LOT
- Top Defect
- 최근 FAIL TEST
- AI 품질 분석 리포트
- 이전 개선 활동

---

# Future Work

- User Authentication
- Customer Claim Management
- Shipment Management
- Notification Service

---

# Development Status

- [x] Domain Model
- [x] ERD Design
- [x] API Design
- [x] Spring Boot Project
- [x] React Project
- [ ] Dashboard
- [ ] AI Quality Report

---

# Author

Hwang YouBeen
