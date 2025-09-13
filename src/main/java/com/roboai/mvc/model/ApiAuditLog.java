
package com.roboai.mvc.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * ==========================
 * API 감사 로그 테이블 엔티티
 * ==========================
 * - 요청 메타데이터를 DB에 저장하기 위한 JPA 엔티티입니다.
 * - Flyway V1 마이그레이션에서 동일 구조의 테이블을 생성합니다.
 */
@Entity
@Table(name = "api_audit_logs")
public class ApiAuditLog {

    /** 기본 키 (자동 증가) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 요청 경로 (예: /api/auth/login) */
    @Column(length = 255, nullable = false)
    private String path;

    /** HTTP 메서드 (GET/POST/PUT/DELETE 등) */
    @Column(length = 10, nullable = false)
    private String method;

    /** HTTP 상태코드 (예: 200, 401, 500 등) */
    private Integer status;

    /** 요청 지연시간(ms) */
    @Column(name = "latency_ms")
    private Integer latencyMs;

    /** 클라이언트 IP (IPv4/IPv6 최대 길이 고려 45자) */
    @Column(length = 45)
    private String ip;

    /** 사용자 에이전트 문자열 */
    @Column(name = "user_agent", length = 400)
    private String userAgent;

    /** 세션 ID (세션 생성된 경우에만 기록) */
    @Column(name = "session_id", length = 64)
    private String sessionId;

    /** 로그인된 사용자 ID (확장 포인트, 현재는 null) */
    @Column(name = "user_id")
    private Long userId;

    /** 생성 시각 (서버 기준) */
    @Column(name = "created_at")
    private Instant createdAt;

    /** 영속화 전(created_at 자동 세팅) */
    @PrePersist
    void prePersist() {
        if (createdAt == null) createdAt = Instant.now();
    }

    // ====== Getter/Setter (IDE 자동 생성 가능) ======
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Integer getLatencyMs() { return latencyMs; }
    public void setLatencyMs(Integer latencyMs) { this.latencyMs = latencyMs; }
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
