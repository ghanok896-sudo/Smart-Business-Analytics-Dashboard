package com.smartbusiness.dashboard.controller;

import org.springframework.web.bind.annotation.*;
import com.smartbusiness.dashboard.dto.LoginRequest;
import com.smartbusiness.dashboard.dto.RegisterRequest;
import com.smartbusiness.dashboard.model.User;
import com.smartbusiness.dashboard.service.AuthenticationService;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final AuthenticationService service;

    public AuthenticationController(
            AuthenticationService service) {
        this.service = service;
    }

    // =========================
    // REGISTER
    // =========================
    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {
        User user = new User();
        user.setUsername(
                request.getUsername()
        );
        user.setPassword(
                request.getPassword()
        );
        user.setRole(
                request.getRole()
        );
        return service.register(user);
    }


    // =========================
    // LOGIN
    // =========================
    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {
        return service.login(
                request.getUsername(),
                request.getPassword()
        );

    }

    // =========================
    // LOGOUT
    // =========================
    @PostMapping("/logout")
    public String logout() {
        return service.logout();

    }

    // =========================
    // SESSION CHECK
    // =========================
    @GetMapping("/session")
    public String getSession()
    {

        User user = service.getCurrentUser();


        if(user == null)
        {
            return "No Active Session";
        }
        return "Session Active : "
                + user.getUsername()
                + " Role : "
                + user.getRole();
    }
}