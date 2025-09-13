
package com.roboai.mvc.controller;

import com.roboai.mvc.repository.ApiAuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * =================
 * 관리자 화면 컨트롤러
 * =================
 * - /admin/logs 요청 시 DB에 적재된 요청 감사 로그를 목록으로 보여줍니다.
 * - 템플릿 엔진(Thymeleaf)으로 간단히 표를 렌더링합니다.
 */
@Controller
public class AdminController {

    private final ApiAuditLogRepository repo;

    @Autowired
    public AdminController(ApiAuditLogRepository repo) {
        this.repo = repo;
    }

    /** GET /admin/logs: 감사 로그 전체 조회 후 템플릿으로 전달 */
    @GetMapping("/admin/logs")
    public String logs(Model model) {
        model.addAttribute("items", repo.findAll());
        return "admin/logs";
    }
}
