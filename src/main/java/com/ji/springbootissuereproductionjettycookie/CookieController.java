package com.ji.springbootissuereproductionjettycookie;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CookieController {
    @GetMapping("/")
    public String home(HttpSession session) {
        // 첫 방문이면 "New", 재방문이면 "Old" 반환
        if (session.isNew()) {
            return "New User";
        }
        return "Old User";
    }
}