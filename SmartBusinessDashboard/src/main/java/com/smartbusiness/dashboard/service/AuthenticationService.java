package com.smartbusiness.dashboard.service;

import org.springframework.stereotype.Service;
import com.smartbusiness.dashboard.model.User;
import com.smartbusiness.dashboard.repository.UserRepository;
import com.smartbusiness.dashboard.session.UserSession;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final UserSession session;

    public AuthenticationService(
            UserRepository userRepository,
            UserSession session) {

        this.userRepository = userRepository;
        this.session = session;

    }



    // =========================
    // USER REGISTRATION
    // =========================
    public String register(User user) {

        boolean exists =
                userRepository.existsByUsername(
                        user.getUsername()
                );
        if(exists) {
            return "Username already exists";

        }
        userRepository.save(user);
        return "Registration Successful";
    }

    // =========================
    // USER LOGIN
    // =========================
    public String login(
            String username,
            String password) {
        User user =
                userRepository.findByUsername(username);
        if(user != null &&
           user.getPassword().equals(password)) {
            session.createSession(user);
            return "Login Successful : "
                    + user.getRole();
        }
        return "Invalid Username or Password";
    }

    // =========================
    // USER LOGOUT
    // =========================
    public String logout() {
        if(session.isLoggedIn()) {
            session.destroySession();
            return "Logout Successful";

        }
        return "No Active Session Found";
    }

    // =========================
    // CURRENT SESSION
    // =========================
    public User getCurrentUser() {

        return session.getCurrentUser();
    }
}