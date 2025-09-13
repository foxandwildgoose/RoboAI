
package com.roboai.mvc.service;

import com.roboai.mvc.model.ApiAuditLog;
import com.roboai.mvc.repository.ApiAuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * =====================
 * 감사 로그 저장 서비스
 * =====================
 * - 인터셉터/컨트롤러 등에서 감사 로그를 손쉽게 저장하기 위한 서비스 레이어입니다.
 */
@Service
public class AuditService {

    private final ApiAuditLogRepository repo;

    @Autowired
    public AuditService(ApiAuditLogRepository repo) {
        this.repo = repo;
    }

    /** 감사 로그 1건 저장 */
    public void save(ApiAuditLog log) {
        repo.save(log);
    }
}
