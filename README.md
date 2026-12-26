# News Article REST API

뉴스 기사를 생성하고 조회·수정·삭제할 수 있는 REST API 서버입니다.

## 기술 스택

- Java 17
- Spring Boot 4.0.11
- Spring Data JPA
- Hibernate
- SQLite
- Gradle

## 실행 환경

- JDK 17 이상
- 별도의 데이터베이스 서버 설치 불필요
- 기본 서버 포트: `8080`

## 프로젝트 실행 방법

### 1. 저장소 Clone

```bash
git clone https://github.com/mochalike00-dotcom/news.git
cd news/news
```

저장소 최상위 폴더 안에 실제 Spring Boot 프로젝트 폴더인 `news`가 있습니다.

### 2. 서버 실행

Windows PowerShell:

```powershell
.\gradlew.bat bootRun
```

macOS / Linux:

```bash
./gradlew bootRun
```

서버가 정상적으로 실행되면 다음 주소에서 API를 호출할 수 있습니다.

```text
http://localhost:8080
```

### 3. 데이터베이스

SQLite를 사용하므로 별도의 DB 서버 설치나 실행이 필요하지 않습니다.

서버 실행 시 `news.db` 파일이 생성되며, JPA의 스키마 자동 업데이트 설정에 따라 테이블이 관리됩니다. DB 파일은 로컬 실행 데이터이므로 Git 저장소에는 포함하지 않습니다.

## API 명세

Base URL: `http://localhost:8080`

| Method | Endpoint | 설명 | 성공 응답 |
|---|---|---|---|
| GET | `/api/articles` | 전체 기사 조회 (ID 내림차순) | `200 OK` |
| GET | `/api/articles/{id}` | 특정 기사 조회 | `200 OK` |
| POST | `/api/articles` | 기사 생성 | `201 Created` |
| PUT | `/api/articles/{id}` | 기사 전체 수정 | `200 OK` |
| DELETE | `/api/articles/{id}` | 기사 삭제 | `204 No Content` |

### Article 필드

| 필드 | 타입 | 설명 |
|---|---|---|
| `id` | Long | 기사 고유 ID |
| `title` | String | 제목 |
| `content` | String | 본문 |
| `author` | String | 작성자 |
| `category` | String | 카테고리 (`TECH`, `SOCIETY`, `CULTURE`) |
| `createdAt` | DateTime | 생성 시각 |
| `updatedAt` | DateTime | 마지막 수정 시각 |

### 1. 전체 기사 조회

```http
GET /api/articles
```

응답 예시:

```json
{
  "articles": [
    {
      "id": 2,
      "title": "두 번째 뉴스",
      "content": "뉴스 본문입니다.",
      "author": "홍길동",
      "category": "TECH",
      "createdAt": "2026-12-26T10:00:00",
      "updatedAt": "2026-12-26T10:00:00"
    },
    {
      "id": 1,
      "title": "첫 번째 뉴스",
      "content": "뉴스 본문입니다.",
      "author": "김철수",
      "category": "SOCIETY",
      "createdAt": "2026-12-26T09:00:00",
      "updatedAt": "2026-12-26T09:00:00"
    }
  ],
  "total": 2
}
```

### 2. 특정 기사 조회

```http
GET /api/articles/{id}
```

존재하지 않는 ID를 요청하면 `404 Not Found`를 반환합니다.

### 3. 기사 생성

```http
POST /api/articles
Content-Type: application/json
```

요청 예시:

```json
{
  "title": "새로운 기술 뉴스",
  "content": "새로운 기술에 관한 기사 내용입니다.",
  "author": "홍길동",
  "category": "TECH"
}
```

성공 시 `201 Created`와 생성된 기사 정보를 반환합니다.

### 4. 기사 수정

```http
PUT /api/articles/{id}
Content-Type: application/json
```

요청 예시:

```json
{
  "title": "수정된 기술 뉴스",
  "content": "수정된 기사 내용입니다.",
  "author": "홍길동",
  "category": "CULTURE"
}
```

전체 수정 방식이며, 기존 `createdAt`은 유지하고 `updatedAt`을 갱신합니다. 존재하지 않는 ID는 `404 Not Found`, 유효하지 않은 요청 데이터는 `400 Bad Request`를 반환합니다.

### 5. 기사 삭제

```http
DELETE /api/articles/{id}
```

삭제 성공 시 `204 No Content`를 반환하며 응답 본문은 없습니다. 존재하지 않는 ID는 `404 Not Found`를 반환합니다.

## 입력값 검증 및 예외 처리

기사 생성 및 수정 요청에 다음 검증을 적용합니다.

| 필드 | 검증 조건 |
|---|---|
| `title` | 공백만 입력 불가, 1~100자 |
| `content` | 공백만 입력 불가, 1~5000자 |
| `author` | 공백만 입력 불가, 1~30자 |
| `category` | `TECH`, `SOCIETY`, `CULTURE` 중 하나 |

정의되지 않은 추가 JSON 속성도 허용하지 않습니다.

에러 응답 형식:

```json
{
  "error": "ARTICLE_NOT_FOUND",
  "message": "해당 기사를 찾을 수 없습니다."
}
```

주요 에러 코드:

| HTTP Status | Error Code | 설명 |
|---|---|---|
| 400 | `VALIDATION_ERROR` | 요청 데이터 검증 실패 |
| 404 | `ARTICLE_NOT_FOUND` | 요청한 기사를 찾을 수 없음 |

## 테스트

API 정상 동작 및 예외 케이스를 확인했습니다.

제출용 테스트 증빙 이미지는 저장소 최상위 기준 `docs/test-results/` 폴더에 추가할 수 있습니다.

권장 증빙 항목:

- 전체 기사 조회 성공
- 단건 기사 조회 성공 및 존재하지 않는 ID 조회
- 기사 생성 성공
- 기사 수정 성공 및 잘못된 요청 데이터
- 기사 삭제 성공 및 존재하지 않는 ID 삭제
- 필수값 누락, 글자 수 초과, 잘못된 카테고리 등 유효성 검증

## 프로젝트 구조

```text
news/
├── .gitignore
├── README.md
└── news/
    ├── build.gradle
    ├── gradlew
    ├── gradlew.bat
    ├── settings.gradle
    └── src/
        ├── main/
        │   ├── java/com/example/news/
        │   │   ├── NewsApplication.java
        │   │   ├── article/
        │   │   │   ├── Article.java
        │   │   │   ├── ArticleController.java
        │   │   │   ├── ArticleRepository.java
        │   │   │   ├── ArticleService.java
        │   │   │   └── dto/
        │   │   │       ├── ArticleListResponse.java
        │   │   │       ├── ArticleRequest.java
        │   │   │       └── ArticleResponse.java
        │   │   └── global/exception/
        │   │       ├── ArticleNotFoundException.java
        │   │       └── GlobalExceptionHandler.java
        │   └── resources/
        │       └── application.yaml
        └── test/
            └── java/com/example/news/
                └── NewsApplicationTests.java
```
