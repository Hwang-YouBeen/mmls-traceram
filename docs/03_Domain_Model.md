# Domain Model

## Project

MMLS (Memory Module Lifecycle Management System)

Subtitle

AI-powered Quality & Traceability Platform

---

# 1. Overview

MMLS는 메모리 모듈(RAM)의 생산부터 TEST, 품질관리, 개선활동까지의 데이터를 통합 관리하는 Manufacturing DX 플랫폼이다.

시스템은 LOT 단위의 생산 이력을 관리하며, 생산 과정에서 발생하는 TEST 결과와 품질 데이터를 기반으로 AI 분석 및 개선 활동을 지원한다.

본 프로젝트의 핵심 목표는 다음과 같다.

- 생산 데이터 통합 관리
- LOT 기반 Traceability 확보
- Dashboard 기반 품질 모니터링
- AI 기반 품질 분석 및 개선 지원

---

# 2. Business Flow

Product 등록

↓

Production LOT 생성

↓

SMT 수행

↓

Module 생산

↓

TEST 수행

↓

PASS / FAIL 판정

↓

Quality Report 생성

↓

AI 분석

↓

Improvement 등록

↓

Dashboard 반영

---

# 3. Domain Model

## Product

제품 자체를 의미한다.

예)

DDR5 Gaming

32GB

6400MHz

Product는 Master Data이다.

생산과 관계없이 유지된다.

---

## ProductionLot

동일한 생산 조건에서 생산된 제품 그룹.

LOT는 Manufacturing Transaction의 중심이다.

모든 생산 데이터는 LOT를 기준으로 관리된다.

예)

LOT240701001

DDR5

500EA

Line A

---

## Module

실제 생산된 메모리 모듈.

하나의 LOT에는 여러 Module이 존재한다.

각 Module은 고유 Serial Number를 가진다.

Module 단위의 추적을 지원하기 위한 Entity이다.

---

## ProductionLine

생산라인.

예)

Line A

Line B

Line C

LOT는 하나의 Production Line에서 생산된다.

---

## SMT Machine

SMT 설비.

Module 생산 시 사용되는 설비이다.

SMT Machine 정보는 Traceability를 위해 저장된다.

---

## SMT Process

LOT 생산 과정에서 수행된 SMT 공정.

사용 장비

공정 시간

온도

상태

등을 관리한다.

---

## TestResult

Module에 대해 수행한 TEST 결과.

대표 TEST

Read

Write

Speed

Thermal

Aging

측정값과 기준값을 함께 저장한다.

PASS / FAIL만 저장하지 않는다.

---

## DefectType

불량 유형 Master.

예)

Thermal Error

Read Error

Write Error

Timing Error

Power Error

TestResult는 DefectType을 참조한다.

---

## QualityReport

LOT 전체의 품질 분석 결과.

수율

불량률

불량 유형

품질 요약

등을 저장한다.

---

## AIReport

LLM이 생성한 품질 분석 리포트.

예)

Thermal Error가 증가하고 있습니다.

SMT-03 설비 점검을 권장합니다.

---

## ImprovementAction

품질 개선 활동.

문제

↓

원인

↓

개선

↓

효과

를 기록한다.

CAPA(Corrective and Preventive Action)를 단순화한 Entity이다.

---

# 4. Design Principle

## Product와 LOT 분리

Product는 설계정보(Master Data)

LOT는 생산실적(Transaction Data)

를 관리한다.

---

## Module 추가

LOT 단위뿐 아니라

Module 단위 Traceability를 지원하기 위해 추가하였다.

---

## DefectType 분리

불량 유형을 Master Data로 관리하여

검색성과 데이터 정합성을 확보하였다.

---

## AIReport 분리

LLM 결과를 독립적으로 저장하여

향후 다양한 AI 모델을 적용할 수 있도록 설계하였다.

---

# 5. Core Value

Traceability

Quality

Manufacturing DX

Data-driven Decision Making

AI Analysis