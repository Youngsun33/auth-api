# auth-api
가입자 인증·조회 시스템을 참고해 만든 회원 등록·조회 API (연습 프로젝트)

## 기술 스택
Java 17, Spring Boot 4.2, Spring Data JPA, H2

## API
- POST /api/members : 회원 등록 (이메일 중복 시 409)
- GET /api/members/{id} : 회원 조회 (없으면 404)

## 실행 방법
```
# Windows
./gradlew.bat bootRun

# macOS / Linux
./gradlew bootRun
```