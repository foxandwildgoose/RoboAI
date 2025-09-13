
package com.roboai.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * ========================
 * 홈/인덱스 라우팅 컨트롤러
 * ========================
 * - /index, /home 으로 들어온 요청을 모두 /site/index.html 로 포워딩합니다.
 * - 템플릿을 사용하지 않고 정적 HTML을 그대로 서빙하는 방식입니다.
 */
@Controller
public class HomeController {

    @GetMapping({"/index", "/home"})
    public String home() {
        return "forward:/site/index.html";
    }
}
