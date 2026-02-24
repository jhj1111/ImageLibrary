# Testing Module & Unit Test Guide (NiA Pattern)

본 문서는 `Now in Android (NiA)` 프로젝트의 테스트 구조를 참고하여, 우리 프로젝트의 `core:testing` 모듈 및 Unit Test 환경을 구축하고 이해하기 위한 가이드입니다.

---

## 1. 테스트 모듈의 패키지 구조 및 역할

`core:testing` 모듈은 프로젝트 전반에서 공통으로 사용되는 테스트 유틸리티와 가짜 객체(Fake/Test Objects)를 관리합니다.

### 1) `com.example.testing.di` (Hilt Test Modules)
*   **역할**: 테스트 환경에서 실제 의존성(Network, Database, Dispatcher 등)을 가짜 객체로 교체하는 Hilt 모듈을 정의합니다.
*   **핵심 어노테이션**: `@TestInstallIn`, `@replaces`
*   **코드 예시 (`TestDispatchersModule.kt`)**:
    ```kotlin
    @Module
    @TestInstallIn(
        components = [SingletonComponent::class],
        replaces = [DispatchersModule::class]
    )
    object TestDispatchersModule {
        @Provides
        @Dispatcher(ILDispatchers.IO)
        fun providesIODispatcher(testDispatcher: TestDispatcher): CoroutineDispatcher = testDispatcher
    }
    ```

### 2) `com.example.testing.repository` (Test/Fake Repositories)
*   **역할**: 데이터 레이어의 인터페이스를 구현하여, 실제 DB나 네트워크 없이도 비즈니스 로직을 검증할 수 있게 합니다.
*   **구성**: `TestImageRepository`, `TestBookmarkRepository` 등.

### 3) `com.example.testing.util` (Common Test Rules & Utilities)
*   **역할**: 모든 테스트에서 반복되는 설정(Coroutine Main Dispatcher 설정 등)을 캡슐화한 JUnit Rule이나 Helper 클래스를 포함합니다.
*   **구성**: `MainDispatcherRule.kt`, `TestAnalyticsHelper.kt` 등.

### 4) `com.example.testing.data` (Test Data Sets)
*   **역할**: 테스트 코드에서 공통으로 사용할 샘플 데이터(Mock Data)를 정의합니다.
*   **구성**: `TestData.kt` (예: `val sampleImages = listOf(...)`).

---

## 2. FakeRepository vs TestRepository 비교

NiA 패턴에서 이 두 객체는 사용 목적과 제어 방식에 차이가 있습니다.

| 구분 | FakeRepository (Static Fake) | TestRepository (Programmable Fake) |
| :--- | :--- | :--- |
| **주입 방식** | **Hilt**가 자동으로 주입 (`@Inject`) | **테스트 코드에서 수동**으로 생성 (`new`) |
| **제어 방식** | 내부 로직(고정된 데이터)에 따라 동작 | `sendTopics()` 등을 통해 외부에서 **실시간 제어** |
| **주요 용도** | **UI 테스트(ComposeTest)**, 데모 앱 | **Local Unit Test** (ViewModel, UseCase) |
| **패키지 위치** | `core:data-test` (또는 `core:data` 내 테스트 소스) | `core:testing` |

### TestRepository 예시 (ViewModel 테스트용)
```kotlin
class TestImageRepository : ImageRepository {
    private val imagesFlow = MutableSharedFlow<List<Image>>(replay = 1)

    override fun getImages(): Flow<List<Image>> = imagesFlow

    // 테스트 코드에서 이 메서드를 호출하여 UI 상태 변화를 관찰함
    fun sendImages(images: List<Image>) {
        imagesFlow.tryEmit(images)
    }
}
```

---

## 3. Unit Test 작성 시 핵심 개념

### 1) MainDispatcherRule
Android의 `Dispatchers.Main`은 테스트 환경(JVM)에 존재하지 않습니다. 이를 `TestDispatcher`로 교체해주는 Rule이 반드시 필요합니다.
```kotlin
class MyViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()
    
    // ...
}
```

### 2) runTest와 State 제어
Coroutine의 흐름을 동기적으로 제어하기 위해 `runTest`를 사용합니다.
*   **`advanceUntilIdle()`**: 대기 중인 모든 코루틴 작업을 완료할 때까지 시간을 진행시킵니다.
*   **`backgroundScope`**: `StateIn` 등으로 생성된 무한 루프 Flow(핫 스트림)를 테스트할 때, 테스트 종료와 함께 수집을 멈추기 위해 사용합니다.

### 3) ViewModel 테스트 흐름 (AAA 패턴)
1.  **Arrange (준비)**: `TestRepository` 생성, ViewModel 초기화.
2.  **Act (실행)**: `repository.sendData()`, `viewModel.onAction()` 호출.
3.  **Assert (검증)**: `viewModel.uiState.value`가 기대하는 값인지 확인.

---

## 4. 향후 확장 팁
*   **스크린샷 테스트**: UI가 깨지지 않는지 검증하기 위해 `SnapshotTestRule` 등을 추가할 수 있습니다.
*   **Paging 테스트**: Paging 데이터를 테스트하기 위해 `PagingData`를 생성하는 별도의 유틸리티가 필요할 수 있습니다.
