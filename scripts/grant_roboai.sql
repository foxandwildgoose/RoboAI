
-- =========================================
-- 권한만 재적용할 때 사용하는 스크립트
-- =========================================
CREATE DATABASE IF NOT EXISTS `roboai_mvc`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_0900_ai_ci;

CREATE USER IF NOT EXISTS 'roboai'@'localhost' IDENTIFIED BY 'StrongPassword!123';
CREATE USER IF NOT EXISTS 'roboai'@'%' IDENTIFIED BY 'StrongPassword!123';

GRANT ALL PRIVILEGES ON `roboai_mvc`.* TO 'roboai'@'localhost';
GRANT ALL PRIVILEGES ON `roboai_mvc`.* TO 'roboai'@'%';

FLUSH PRIVILEGES;
