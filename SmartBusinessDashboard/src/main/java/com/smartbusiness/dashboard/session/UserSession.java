package com.smartbusiness.dashboard.session;

import org.springframework.stereotype.Component;
import com.smartbusiness.dashboard.model.User;

@Component
public class UserSession {

    private User loggedInUser;

    // Create session
    public void createSession(User user) {
        this.loggedInUser = user;
    }


    // Get current user
    public User getCurrentUser() {
        return loggedInUser;
    }

    // Destroy session
    public void destroySession() {
        this.loggedInUser = null;
    }


    // Check session
    public boolean isLoggedIn() {
        return loggedInUser != null;
    }
}