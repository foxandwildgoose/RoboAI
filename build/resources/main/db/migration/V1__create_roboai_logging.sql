
-- =========================================
-- V1: 요청 감사 로그 테이블 생성 (벤더 공통)
-- =========================================
CREATE TABLE IF NOT EXISTS api_audit_logs (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  path VARCHAR(255) NOT NULL,
  method VARCHAR(10) NOT NULL,
  status INT NULL,
  latency_ms INT NULL,
  ip VARCHAR(45) NULL,
  user_agent VARCHAR(400) NULL,
  session_id VARCHAR(64) NULL,
  user_id BIGINT NULL,
  created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP
);
