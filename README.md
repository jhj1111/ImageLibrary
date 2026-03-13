# 🌊 ImageLibrary

> 고품질 이미지를 탐색하고 오프라인에서도 관리하는 영감(Inspiration) 저장소

끊김 없는 무한 스크롤, Offline-First 데이터 동기화, 그리고 Jetpack Compose 환경에서의 렌더링 성능 최적화를 목표로 개발한 개인 프로젝트입니다.

단순히 기술을 나열하는 것이 아니라, **실제로 마주친 문제를 정의하고 스스로 해결하는 과정**에 집중했습니다.

---

## 📸 스크린샷

| 홈 피드 | 북마크 | 검색 |
|:---:|:---:|:---:|
| ![home](https://github.com/user-attachments/assets/702306f9-2e22-45e2-a6aa-8e8406637854) | ![bookmark](https://github.com/user-attachments/assets/239bd546-70a3-4ff0-8b5c-a58acc18d9ad) | ![search](https://github.com/user-attachments/assets/48e5793a-22a5-48fa-9a1e-d046bd1eb8d9) |

---

## 🛠️ 기술 스택

| 영역 | 사용 기술 |
|---|---|
| **UI** | Jetpack Compose, Material 3, Coil |
| **아키텍처** | Clean Architecture, MVI, Multi-Module |
| **네트워크** | Retrofit2, OkHttp3, kotlinx.serialization |
| **로컬 데이터** | Room, Paging 3 (RemoteMediator) |
| **비동기** | Coroutines, Flow |
| **DI** | Hilt |
| **테스트** | JUnit4, MockK, Turbine, Coroutines Test |
| **코드 품질** | Detekt, Ktlint |

---

## 🏗️ 아키텍처

확장성, 빌드 속도, 관심사 분리를 고려해 **Multi-Module 기반 Clean Architecture + MVI 패턴**을 채택했습니다.

### MVI & 단방향 데이터 흐름 (UDF)

상태 변화를 예측 가능하게 만들고 테스트 용이성을 높이기 위해 MVI 패턴을 도입했습니다.

- **State**: 화면이 그려야 할 모든 데이터를 담는 불변 객체
- **Intent**: 사용자의 모든 상호작용 (클릭, 스크롤 등)
- **Effect**: 네비게이션, 토스트 등 일회성 이벤트. `Channel`로 처리하여 상태 유실을 방지

### 모듈 구조

```mermaid
graph TD
App[":app"] --> FeatureHome[":feature:home"]
App --> FeatureSearch[":feature:search"]
App --> FeatureBookmark[":feature:bookmark"]

FeatureHome --> Domain[":core:domain"]
FeatureSearch --> Domain
FeatureBookmark --> Domain

Domain --> Model[":core:model"]

Data[":core:data"] --> Domain
Data --> Network[":core:network"]
Data --> Database[":core:database"]
Data --> Model
```

`:core:domain` 모듈은 안드로이드 프레임워크 의존성을 완전히 배제한 **순수 Kotlin 모듈**로 구성했습니다. 덕분에 비즈니스 로직 단위 테스트가 빠르게 실행되며, 특정 플랫폼에 종속되지 않는 독립적인 테스트 환경을 확보했습니다.

---

## 💡 핵심 기술 도전과 해결 과정

### 1. Offline-First 구현 — RemoteMediator로 SSOT 확보

**문제 정의**

무한 스크롤 환경에서 두 가지 문제가 동시에 발생했습니다.
- 네트워크가 끊기면 이전에 본 피드를 다시 탐색할 수 없는 사용자 경험 단절
- 서버 데이터와 로컬 DB 사이의 페이지 동기화 불일치

단순히 API 응답을 캐싱하는 방식으로는 무한 스크롤의 페이지 상태와 DB 상태가 어긋나는 문제를 해결할 수 없었습니다.

**해결 방법**

Paging 3의 `RemoteMediator`를 구현하여 Room DB를 **유일한 진실의 원천(SSOT)** 으로 설정했습니다.

- API에서 가져온 모든 데이터를 Room에 먼저 캐싱하고, UI는 오직 Room의 `PagingSource`만 구독하여 화면을 구성합니다.
- 네트워크 상태와 무관하게 일관된 UI를 보장하며, 오프라인 상태에서도 마지막으로 로드된 피드를 탐색할 수 있습니다.
- 북마크 데이터는 피드 캐시 초기화(invalidation)에 영향받지 않도록 **독립된 `BookmarkEntity` 테이블**로 분리하여 영속성을 별도로 보장했습니다.

---

### 2. Compose 렌더링 최적화 — 레이아웃 흔들림(Layout Shift) 제거

**문제 정의**

`LazyVerticalStaggeredGrid`에서 높이가 제각각인 고해상도 이미지를 로드할 때 두 가지 현상이 발생했습니다.
- 이미지 다운로드 완료 시점에 그리드 셀의 높이가 갑자기 바뀌는 **Layout Shift**
- 이에 따른 불필요한 **리컴포지션 연쇄 발생과 프레임 드랍(Jank)**

이미지 로딩 라이브러리의 플레이스홀더만으로는 해결이 불가능했습니다. 이미지 크기를 미리 알지 못하면, 공간 자체를 사전에 할당할 수 없기 때문입니다.

**해결 방법**

문제의 근원을 "렌더링 시점"이 아닌 "데이터 설계 시점"에서 해결했습니다.

- API 응답 DTO에서 `width`와 `height`를 추출하고, **Domain 레이어에서 `aspectRatio`를 사전 계산**하여 UI Model에 포함시켰습니다.
- Compose UI에서 `Modifier.aspectRatio()`를 적용해 이미지 다운로드 전에 셀 크기를 확정, 리컴포지션 비용을 최소화했습니다.
- Paging Key를 `itemKey`로 제공하여 스크롤 시 불필요한 아이템 재구성을 방지했습니다.

> **결과**: 이미지 로드 중 발생하던 Layout Shift가 완전히 제거되었고, 빠른 스크롤 시에도 안정적인 60fps 렌더링을 확보했습니다.

---

## 📂 프로젝트 구조

```
ImageLibrary/
├── app/                   # 앱 진입점, Navigation 설정
├── core/
│   ├── data/              # Repository 구현체, RemoteMediator
│   ├── database/          # Room DB, DAO, Entity
│   ├── domain/            # UseCase, Repository 인터페이스 (순수 Kotlin)
│   ├── model/             # 공유 도메인 모델
│   └── network/           # Retrofit API, DTO
└── feature/
    ├── home/              # 홈 피드 화면
    ├── search/            # 검색 화면
    └── bookmark/          # 북마크 화면
```
