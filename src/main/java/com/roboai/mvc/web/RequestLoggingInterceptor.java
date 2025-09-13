
package com.roboai.mvc.web;

import com.roboai.mvc.model.ApiAuditLog;
import com.roboai.mvc.service.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * ===============================
 * 요청 감사 로깅 인터셉터(서버측 미들웨어)
 * ===============================
 * - 모든 요청에 대해 다음 정보를 DB에 적재합니다.
 *   경로(path), HTTP 메서드, 응답 상태코드, 지연시간(ms), 클라이언트 IP, User-Agent, 세션ID
 * - 예외 발생 시 서비스 동작에 영향이 없도록 try-catch로 감쌉니다.
 */
@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    private final AuditService audit;

    /** 요청 시작 시간을 저장할 키 */
    private static final String ATTR = "roboai_req_start";

    @Autowired
    public RequestLoggingInterceptor(AuditService audit) {
        this.audit = audit;
    }

    /** 컨트롤러 진입 전: 시작 시간 기록 */
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) {
        req.setAttribute(ATTR, System.currentTimeMillis());
        return true;
    }

    /** 요청 처리 완료 후: 감사 로그 엔티티 생성 → DB 저장 */
    @Override
    public void afterCompletion(HttpServletRequest req, HttpServletResponse res, Object handler, Exception ex) {
        try {
            Long start = (Long) req.getAttribute(ATTR);
            Integer latency = start == null ? null : (int) (System.currentTimeMillis() - start);

            // 프록시/클라우드플레어 뒤에 있을 수 있으므로 원 IP 후보 헤더 확인
            String ip = firstHeader(req, "X-Forwarded-For", "CF-Connecting-IP", "X-Real-IP");
            if (ip != null && ip.contains(",")) {
                ip = ip.split(",")[0].trim();
            }

            // 세션이 만들어진 경우만 세션ID 기록
            String sessionId = (req.getSession(false) != null) ? req.getSession(false).getId() : null;

            // 엔티티 생성 및 필드 채우기
            ApiAuditLog log = new ApiAuditLog();
            log.setPath(req.getRequestURI());
            log.setMethod(req.getMethod());
            log.setStatus(res.getStatus());
            log.setLatencyMs(latency);
            log.setIp(ip != null ? ip : req.getRemoteAddr());
            log.setUserAgent(req.getHeader("User-Agent"));
            log.setSessionId(sessionId);

            // 저장
            audit.save(log);
        } catch (Exception ignore) {
            // 로깅 중 오류는 무시하여 본 처리에 영향 없도록 함
        }
    }

    /** 여러 헤더 중 첫 번째로 발견되는 값 반환 */
    private String firstHeader(HttpServletRequest req, String... keys) {
        for (String k : keys) {
            String v = req.getHeader(k);
            if (v != null && !v.isBlank()) return v;
        }
        return null;
    }
}
