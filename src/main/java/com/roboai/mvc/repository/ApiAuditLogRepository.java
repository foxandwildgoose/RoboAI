
package com.roboai.mvc.repository;

import com.roboai.mvc.model.ApiAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ==========================
 * 감사 로그 JPA 리포지토리
 * ==========================
 * - 기본 CRUD 메서드를 그대로 사용합니다.
 * - 필요 시 커스텀 쿼리 메서드를 추가할 수 있습니다.
 */
public interface ApiAuditLogRepository extends JpaRepository<ApiAuditLog, Long> {}
