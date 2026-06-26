# API Overview

## Project

MMLS (Memory Module Lifecycle Management System)

AI-powered Quality & Traceability Platform

---

# 1. Overview

MMLS는 메모리 모듈 생산 데이터를 관리하고 품질 분석 및 Traceability를 제공하는 시스템이다.

RESTful API 기반으로 설계하며 Dashboard를 중심으로 데이터를 조회할 수 있도록 구현한다.

---

# 2. API Convention

| Method | Purpose |
|---------|----------|
| GET | 조회 |
| POST | 생성 |
| PUT | 전체 수정 |
| PATCH | 부분 수정 |
| DELETE | 삭제 |

Base URL

```
/api/v1
```

---

# 3. Product API

## 제품 목록 조회

GET

```
/api/v1/products
```

---

## 제품 상세 조회

GET

```
/api/v1/products/{id}
```

---

## 제품 등록

POST

```
/api/v1/products
```

---

## 제품 수정

PATCH

```
/api/v1/products/{id}
```

---

## 제품 삭제

DELETE

```
/api/v1/products/{id}
```

---

# 4. Production LOT API

## LOT 목록 조회

GET

```
/api/v1/lots
```

---

## LOT 상세 조회

GET

```
/api/v1/lots/{id}
```

---

## LOT 생성

POST

```
/api/v1/lots
```

---

## LOT 상태 변경

PATCH

```
/api/v1/lots/{id}
```

---

# 5. Module API

## Module 목록 조회

GET

```
/api/v1/modules
```

---

## Module 상세 조회

GET

```
/api/v1/modules/{id}
```

---

## Module 생성

POST

```
/api/v1/modules
```

---

# 6. Test Result API

## TEST 결과 조회

GET

```
/api/v1/tests
```

---

## Module TEST 결과 조회

GET

```
/api/v1/modules/{id}/tests
```

---

## TEST 결과 등록

POST

```
/api/v1/tests
```

---

# 7. Quality Report API

## 품질 보고서 조회

GET

```
/api/v1/reports
```

---

## LOT 품질 보고서 조회

GET

```
/api/v1/lots/{id}/report
```

---

## 품질 보고서 생성

POST

```
/api/v1/reports
```

---

# 8. Improvement API

## 개선 활동 조회

GET

```
/api/v1/improvements
```

---

## 개선 활동 등록

POST

```
/api/v1/improvements
```

---

# 9. Dashboard API

Dashboard는 본 프로젝트의 핵심 기능이다.

Dashboard에서는 생산 현황과 품질 정보를 통합하여 조회한다.

---

## Dashboard Summary

GET

```
/api/v1/dashboard/summary
```

Response

- 오늘 생산량
- 오늘 수율
- 현재 불량률
- 진행 중인 LOT 수

---

## Yield Trend

GET

```
/api/v1/dashboard/yield
```

Response

- 날짜별 수율

---

## Defect Statistics

GET

```
/api/v1/dashboard/defects
```

Response

- 불량 유형별 발생 건수
- Top Defect

---

## Recent Failed Tests

GET

```
/api/v1/dashboard/recent-fails
```

Response

- 최근 FAIL TEST 목록

---

## AI Quality Report

GET

```
/api/v1/dashboard/ai-report
```

Response

- AI 품질 분석
- 개선 권장 사항

---

# 10. Future API

다음 기능은 향후 확장 기능으로 고려한다.

- Authentication API
- User Management API
- Customer Claim API
- Shipment API
- Notification API