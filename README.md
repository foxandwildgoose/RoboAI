
# RoboAI MVC Pro — 한국어 문서 & 주석 추가판

## 1) 개요
- 이 프로젝트는 **RoboAI 웹페이지**를 **Spring Boot (3.5.0)** 로 구동하고,
  **MVC 패턴** + **정적 리소스(HTML/CSS/JS)** 서빙 + **요청 감사 로그 DB 적재** + **간단한 로그인 API** 를
  포함하는 **학습/데모용** 예제입니다.
- 기본 데이터소스는 **H2(in-memory)** 로 설정되어 있어 **프로필 없이도 즉시 실행**됩니다.
- **MySQL** 환경으로 전환할 수 있도록 **Flyway 마이그레이션**과 **Windows 자동 스크립트**를 제공합니다.

---

## 2) 주요 기능
1. **정적 웹페이지 서빙**
   - `/` → `static/site/index.html` 로 포워딩
   - `/assets/**` → `static/site/assets/**` 매핑
2. **요청 감사 로그(Audit)**
   - 모든 요청에 대해 경로/메서드/상태/지연시간/IP/User-Agent/세션ID를 DB에 저장
   - `/admin/logs` 에서 로그 목록을 템플릿으로 확인
3. **로그인(데모) API**
   - `POST /api/auth/login`
   - `demo@ai.dev / demo1234!` 입력 시 토큰/세션ID 반환
4. **플라이웨이(Flyway) 마이그레이션**
   - `V1__create_roboai_logging.sql` : 감사 로그 테이블
   - `V2__create_users_and_seed_demo.sql` : 사용자 테이블 + 데모 시드 (벤더중립 SQL)
5. **프로필 구성**
   - 기본(H2) / `local-roboai`(MySQL roboai 계정) / `local-root`(MySQL root)

---

## 3) 프로젝트 구조 (중요 파일 설명)
```
src/main/java/com/roboai/mvc/
  RoboAiMvcApplication.java         # 스프링 부트 메인
  config/WebConfig.java             # 인터셉터/정적리소스/라우팅 설정
  controller/
    HomeController.java             # /index, /home → /site/index.html
    AdminController.java            # /admin/logs (템플릿 렌더)
  api/
    AuthController.java             # 데모 로그인 API
    AnalyticsController.java        # 세션 이벤트(204) API
  web/
    RequestLoggingInterceptor.java  # 요청 감사 로깅
  model/ApiAuditLog.java            # 감사 로그 엔티티 (JPA)
  repository/ApiAuditLogRepository.java
  service/AuditService.java

src/main/resources/
  static/site/                      # 붙임 웹페이지(index.html, assets/**)
  templates/admin/logs.html         # 관리자 로그 화면(Thymeleaf)
  db/migration/
    V1__create_roboai_logging.sql
    V2__create_users_and_seed_demo.sql
  application.yml                   # 기본=H2
  application-local-roboai.yml      # MySQL(roboai)
  application-local-root.yml        # MySQL(root)

scripts/
  full_reset.sql                    # DB/계정/권한 초기화
  seed_demo.sql                     # 데모 유저 시드
  grant_roboai.sql                  # 권한만 재적용
  win/
    01_full_reset_and_test.bat      # 초기화+시드+로그인 테스트(루트PW)
    02_run_local_h2.bat             # H2 즉시 실행
    03_run_local_mysql_roboai.bat   # MySQL(roboai) 실행
    04_run_local_mysql_root.bat     # MySQL(root) 실행
```

---

## 4) 실행 방법

### A. H2로 바로 실행(Gradle 필요)
```cmd
cd /d "C:\Users\sh\Spring-study\roboai-mvc-pro-krdoc"
scripts\win\02_run_local_h2.bat
```
- 브라우저: http://localhost:8080/  (관리자: http://localhost:8080/admin/logs)

> 배치에서 `[ERROR] Gradle not found` 라면, IntelliJ에서 **Gradle → Tasks → application → bootRun** 을 실행하세요.

### B. MySQL 자동 초기화 → 실행
```cmd
cd /d "C:\Users\sh\Spring-study\roboai-mvc-pro-krdoc"
scripts\win\01_full_reset_and_test.bat   # 루트 비번 입력
scripts\win\03_run_local_mysql_roboai.bat
```
- 01번 배치는 내부적으로
  1) `full_reset.sql` 적용( DB/사용자/권한 초기화 )
  2) `seed_demo.sql` 적용( 데모 유저 삽입 )
  3) `SELECT 1` 로 roboai 계정 연결 테스트
- 비밀번호는 `MYSQL_PWD` 환경변수로 전달되어 특수문자에도 안전합니다.

---

## 5) 로그인 방법 (데모)
- **엔드포인트**: `POST /api/auth/login`
- **Body(JSON)**:
  ```json
  { "email": "demo@ai.dev", "password": "demo1234!" }
  ```
- **성공 응답**(200):
  ```json
  { "token": "...", "displayName": "Demo User", "sessionId": "..." }
  ```
- 실패 시 401( `{"error":"invalid_credentials"}` ).

---

## 6) 트러블슈팅
- `Gradle not found`
  - IntelliJ의 **Gradle → bootRun** 을 사용
  - 또는 Gradle 설치 후 PATH 등록
- `mysql 명령을 찾을 수 없음`
  - MySQL bin 폴더를 PATH에 추가
  - 또는 배치 파일의 `mysql` 을 절대경로로 변경
- `Access denied (1045)`
  - MySQL 서비스 실행 여부 확인(services.msc)
  - 루트 비번 재확인, `01_full_reset_and_test.bat` 다시 수행
- `포트 충돌`
  - 배치 실행 뒤에 `-Dserver.port=8081` 추가

---

## 7) 확장 포인트(예시)
- Spring Security + BCrypt 도입, 실제 세션/토큰 인증
- 관리자 로그 화면에서 검색/필터/CSV 다운로드
- Docker Compose(App + MySQL + Adminer)로 원클릭 기동

---

## 8) 참고
- 배치파일은 콘솔 인코딩 문제를 피하려고 **영문 메시지**만 출력합니다. (코드/문서는 한글 주석 제공)
- 붙임 웹페이지 zip이 존재하지 않으면 `static/site/index.html` 에 **임시 페이지**가 생성되어
  데모 로그인 테스트만 가능합니다. 실제 페이지는 `static/site/` 에 교체 배치하세요.
