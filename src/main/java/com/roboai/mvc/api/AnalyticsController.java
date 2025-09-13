
package com.roboai.mvc.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * ========================
 * 클라이언트 분석(데모) API
 * ========================
 * - 세션 시작 등 최소 이벤트를 서버로 받아 204로 응답합니다.
 * - 실제 운영에서는 요청 본문을 검증/필터링하여 저장하도록 확장할 수 있습니다.
 */
@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    /** POST /api/analytics/session: 세션 시작 이벤트(데모) */
    @PostMapping("/session")
    public ResponseEntity<?> session(@RequestBody(required = false) Map<String, Object> body) {
        // 본문을 저장하지 않고 204 No Content 로 응답
        return ResponseEntity.noContent().build();
    }
}
