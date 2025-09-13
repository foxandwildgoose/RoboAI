
package com.roboai.mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * =============================
 * RoboAI MVC 메인 애플리케이션
 * =============================
 * - Spring Boot 실행 진입점입니다.
 * - main() 메서드에서 스프링 컨텍스트를 띄웁니다.
 * - application.yml 의 기본 데이터소스를 H2(in-memory)로 설정했기 때문에
 *   별도의 프로필 없이도 즉시 서버가 기동됩니다.
 */
@SpringBootApplication
public class RoboAiMvcApplication {
    public static void main(String[] args) {
        // 스프링 애플리케이션 실행
        SpringApplication.run(RoboAiMvcApplication.class, args);
    }
}
