
-- ========================
-- 데모 사용자 시드 스크립트
-- ========================
CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(190) NOT NULL UNIQUE,
  password_plain VARCHAR(190) NOT NULL,
  display_name VARCHAR(190) NOT NULL,
  status VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
  created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO users (email, password_plain, display_name)
SELECT 'demo@ai.dev','demo1234!','Demo User'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email='demo@ai.dev');
