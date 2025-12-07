package com.shuai.hibernate.demo.login.controller;

import com.shuai.hibernate.demo.login.service.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Controller
public class LoginController {

    @Autowired
    private LoginService loginService;

    /**
     * 显示登录页（返回视图名，会被 view resolver 解析为 /jsp/login/login.jsp）
     */
    @GetMapping("/login")
    public String showLogin() {
        return "login/login";
    }

    /**
     * 根路径显示首页（返回视图名，会被解析为 /jsp/index.jsp）
     */
    @GetMapping("/")
    public String showIndex() {
        return "index";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam("username") String username,
                          @RequestParam("password") String password) {

        boolean ok = loginService.authenticate(username, password);

        // 通过 RequestContextHolder 在运行时获取当前请求（避免将 HttpServletRequest 作为构造器/字段注入）
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        assert attrs != null;
        HttpServletRequest request = attrs.getRequest();
        if (ok) {
            request.getSession().setAttribute("user", username);
            return "redirect:/";
        } else {
            request.setAttribute("error", "用户名或密码错误");
            return "login/login";
        }
    }

    @PostMapping("/logout")
    public String doLogout() {
        return "login/login";
    }
}
