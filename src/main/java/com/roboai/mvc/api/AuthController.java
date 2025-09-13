
package com.roboai.mvc.api;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

/**
 * =================
 * 인증(데모) API
 * =================
 * - 클라이언트에서 이메일/비밀번호를 보내면 간단한 데모 인증을 수행합니다.
 * - 실제 운영에서는 Spring Security + BCrypt 해시 + 세션/JWT를 사용하길 권장합니다.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    /** 로그인 요청 바디 모델 (간단 검증 포함) */
    public record LoginReq(@NotBlank @Email String email, @NotBlank String password) {}

    /**
     * POST /api/auth/login
     * - 이메일과 비밀번호를 받아 데모 사용자만 통과시킵니다.
     * - 성공 시 토큰/표시명/세션ID를 반환합니다.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginReq req) {
        // 데모 계정: demo@ai.dev / demo1234!
        if ("demo@ai.dev".equalsIgnoreCase(req.email()) && "demo1234!".equals(req.password())) {
            String token = "demo." + Instant.now().toEpochMilli();
            String sessionId = UUID.randomUUID().toString();
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "displayName", "Demo User",
                    "sessionId", sessionId
            ));
        }
        // 실패 시 401 반환
        return ResponseEntity.status(401).body(Map.of("error", "invalid_credentials"));
    }
}
