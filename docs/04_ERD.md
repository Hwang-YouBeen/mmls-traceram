# ERD (Entity Relationship Diagram)

## Project

MMLS (Memory Module Lifecycle Management System)

AI-powered Quality & Traceability Platform

---

# 1. ERD Overview

MMLS는 메모리 모듈 생산 과정에서 발생하는 데이터를 **LOT 중심으로 관리**하는 Manufacturing DX 플랫폼이다.

모든 생산 데이터는 ProductionLot을 중심으로 연결되며, Product는 Master Data, ProductionLot 이후의 데이터는 Transaction Data로 관리된다.

---

# 2. Entity List

| Entity | Description |
|---------|-------------|
| Product | 메모리 제품 Master Data |
| ProductionLot | 생산 LOT |
| Module | 개별 메모리 모듈 |
| SMTMachine | SMT 설비 |
| SMTProcess | LOT별 SMT 공정 |
| TestType | TEST 종류 Master |
| TestResult | Module TEST 결과 |
| DefectType | 불량 유형 Master |
| QualityReport | LOT 품질 분석 보고서 |
| ImprovementAction | 품질 개선 활동 |

---

# 3. Relationship

Product (1)

↓

ProductionLot (N)

↓

Module (N)

↓

TestResult (N)

ProductionLot (1)

↓

SMTProcess (1)

SMTMachine (1)

↓

SMTProcess (N)

TestType (1)

↓

TestResult (N)

DefectType (1)

↓

TestResult (N)

ProductionLot (1)

↓

QualityReport (N)

↓

ImprovementAction (N)

---

# 4. Cardinality

| Parent | Child | Relationship |
|----------|--------|--------------|
| Product | ProductionLot | 1 : N |
| ProductionLot | Module | 1 : N |
| Module | TestResult | 1 : N |
| TestType | TestResult | 1 : N |
| DefectType | TestResult | 1 : N |
| SMTMachine | SMTProcess | 1 : N |
| ProductionLot | SMTProcess | 1 : 1 |
| ProductionLot | QualityReport | 1 : N |
| QualityReport | ImprovementAction | 1 : N |

---

# 5. Mermaid ERD

```mermaid
erDiagram

PRODUCT ||--o{ PRODUCTION_LOT : produces

PRODUCTION_LOT ||--o{ MODULE : contains

PRODUCTION_LOT ||--|| SMT_PROCESS : executes

SMT_MACHINE ||--o{ SMT_PROCESS : uses

MODULE ||--o{ TEST_RESULT : has

TEST_TYPE ||--o{ TEST_RESULT : defines

DEFECT_TYPE ||--o{ TEST_RESULT : classifies

PRODUCTION_LOT ||--o{ QUALITY_REPORT : summarizes

QUALITY_REPORT ||--o{ IMPROVEMENT_ACTION : generates
```

---

# 6. Entity Description

## Product

Master Data.

메모리 제품 설계 정보를 관리하는 Master Data이다.

### PK

product_id

---

## ProductionLot

생산 단위.

모든 Manufacturing Data의 중심 Entity이다.

### PK

lot_id

### FK

product_id

---

## Module

생산된 개별 메모리 모듈.

Serial Number를 통해 추적 가능하다.

### PK

module_id

### FK

lot_id

---

## SMTMachine

SMT 설비.

### PK

machine_id

---

## SMTProcess

LOT의 SMT 공정을 저장한다.

### PK

process_id

### FK

lot_id

machine_id

---

## TestType

TEST 종류를 관리하는 Master Data.

### PK

test_type_id

예시

- Read
- Write
- Thermal
- Speed
- Aging

---

## TestResult

Module TEST 결과.

PASS / FAIL뿐 아니라 측정값과 기준값을 함께 저장한다.

### PK

test_id

### FK

module_id

test_type_id

defect_type_id

---

## DefectType

불량 유형 Master Data.

### PK

defect_type_id

---

## QualityReport

LOT 전체의 품질 분석 결과.

AI 분석 결과와 관리자 의견을 함께 저장하는 최종 품질 보고서이다.

### PK

report_id

### FK

lot_id

---

## ImprovementAction

품질 개선 활동.

QualityReport를 기반으로 생성된다.

### PK

improvement_id

### FK

report_id

---

# 7. Design Decision

## Product와 ProductionLot 분리

Product는 제품 설계 정보를 저장하는 Master Data이고,

ProductionLot은 생산 실적을 저장하는 Transaction Data이다.

동일한 Product라도 생산일자, 생산수량, TEST 결과는 LOT마다 달라지므로 두 Entity를 분리하였다.

---

## Module Entity 추가

LOT 단위뿐 아니라 Module 단위 Traceability를 지원하기 위해 추가하였다.

개별 메모리 모듈의 Serial Number를 기반으로 불량 제품을 추적할 수 있도록 설계하였다.

---

## TestType 분리

TEST 종류는 향후 추가 및 변경 가능성이 있다.

Master Data로 분리하여 새로운 TEST를 코드 수정 없이 관리할 수 있도록 확장성을 고려하였다.

---

## DefectType 분리

불량 유형의 일관성을 유지하고 검색 성능을 높이기 위해 Master Entity로 분리하였다.

---

## AIReport 제거

AI 분석은 별도의 Entity 대신 QualityReport 내부에 저장한다.

보고서는 AI 분석과 관리자 검토를 포함하는 하나의 결과물로 관리한다.

---

## ImprovementAction 연결

개선 활동은 QualityReport를 기반으로 시작되므로 QualityReport와 연결하였다.