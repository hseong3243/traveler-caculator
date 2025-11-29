## 여행자의 계산기

여행자를 위한 계산기.

## 요구사항

- 사용자는 여행을 생성할 수 있다.
- 생성한 여행은 링크를 통해 다른 사용자와 공유할 수 있다.
- 사용자는 여행을 생성할 때 시작일과 종료일을 설정해야 한다.
- 사용자는 여행을 생성할 때 여행의 이름을 설정해야 한다.
- 사용자는 여행을 생성할 때 여행의 비밀번호를 설정할 수 있다. 비밀번호가 없는 여행은 여행의 링크를 알고 있는 모든 사람이 접근 가능하다. 비밀번호가 있는 여행은 비밀번호를 입력해야지 접근할 수 있다.
- 사용자는 여행에 참여할 여행자를 추가할 수 있다.
- 여행자는 이름을 가진다.
- 여행자는 예산을 가진다.
- 여행자의 예산은 원화 또는 엔화일 수 있다.
- 사용자는 여행자별로 예산을 추가할 수 있다. 또는 전체 예산을 추가하여 여행자에게 (1/여행자의 수)로 분배할 수 있다.
- 사용자는 활동을 만들 수 있다.
- 활동은 여행의 시작일과 종료일 사이에 해당하는 일자를 선택하여 생성 가능하다.
- 활동은 활동일을 가진다.
- 활동은 이름을 가진다.
- 사용자는 여행자별로 활동의 사용금액을 입력할 수 있다. 또는 전체 사용금액을 추가하여 여행자에게 (1/여행자의 수)로 분배할 수 있다. 

## 도메인

### 사용자(Member)

### 여행자(Traveler)

### 여행(Trip)

### 활동(Activity)

## 프로젝트 구조

```
traveler-calculator/
├── src/                    # 백엔드 (Spring Boot + Kotlin)
│   └── main/kotlin/...
├── frontend/               # 프론트엔드 (React + TypeScript + Vite)
│   ├── src/
│   │   ├── api/           # API 통신 설정 및 함수
│   │   ├── App.tsx
│   │   └── main.tsx
│   └── package.json
├── build.gradle.kts
└── README.md
```

## 실행 방법

### 백엔드 실행

```bash
./gradlew bootRun
```

백엔드는 `http://localhost:8080`에서 실행됩니다.

### 프론트엔드 실행

```bash
cd frontend
npm install
npm run dev
```

프론트엔드는 `http://localhost:5173`에서 실행됩니다.

## API 엔드포인트

### 여행 (Trip)
- `POST /api/v1/trips` - 여행 생성
- `GET /api/v1/trips/{id}` - 여행 조회

### 여행자 (Traveler)
- `POST /api/v1/travelers` - 여행자 생성
- `GET /api/v1/travelers?tripId={tripId}` - 여행자 목록 조회
- `PATCH /api/v1/travelers/{id}` - 여행자 수정

### 활동 (Activity)
- `POST /api/v1/activities` - 활동 생성
- `GET /api/v1/activities/{id}` - 활동 조회
- `PATCH /api/v1/activities/{id}` - 활동 수정
