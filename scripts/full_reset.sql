
-- =========================================
-- 전체 초기화 스크립트
-- 1) DB/사용자/권한 초기화
-- 2) 로컬 개발 용도
-- =========================================
DROP DATABASE IF EXISTS `roboai_mvc`;
DROP USER IF EXISTS 'roboai'@'localhost';
DROP USER IF EXISTS 'roboai'@'%';

CREATE DATABASE `roboai_mvc`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;

CREATE USER 'roboai'@'localhost' IDENTIFIED BY 'StrongPassword!123';
CREATE USER 'roboai'@'%' IDENTIFIED BY 'StrongPassword!123';

GRANT ALL PRIVILEGES ON `roboai_mvc`.* TO 'roboai'@'localhost';
GRANT ALL PRIVILEGES ON `roboai_mvc`.* TO 'roboai'@'%';

FLUSH PRIVILEGES;
