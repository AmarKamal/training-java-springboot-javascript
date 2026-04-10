package com.mda.staffsystem.core;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mda.staffsystem.dao.AppUserDAO;
import com.mda.staffsystem.dto.AppUserDTO;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private AppUserDAO appUserDAO;

    // =============================
    // LOGIN PAGE
    // =============================
    @GetMapping("/login")
    public String loginPage() {
        return "login/login";
    }

    // =============================
    // LOGIN (AJAX)
    // =============================
    @PostMapping("/login")
    @ResponseBody
    public Map<String, Object> login(@RequestBody Map<String, String> body,
                                     HttpSession session) {

        String username = body.get("username");
        String password = body.get("password");

        AppUserDTO user = appUserDAO.login(username, password);

        if (user != null) {
            session.setAttribute("user", user);

            Map<String, Object> res = new HashMap<>();
            res.put("username", user.getUsername());

            return res;
        }

        throw new RuntimeException("Invalid login");
    }

    // =============================
    // LOGOUT
    // =============================
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}