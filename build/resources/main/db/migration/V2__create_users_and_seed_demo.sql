
-- =================================================
-- V2: 사용자 테이블 생성 + 데모 사용자 1건 시드삽입
--     (H2/MySQL 공통 문법: WHERE NOT EXISTS)
-- =================================================
CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(190) NOT NULL UNIQUE,
  password_plain VARCHAR(190) NOT NULL,
  display_name VARCHAR(190) NOT NULL,
  status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
  created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO users (email, password_plain, display_name)
SELECT 'demo@ai.dev', 'demo1234!', 'Demo User'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email='demo@ai.dev');
