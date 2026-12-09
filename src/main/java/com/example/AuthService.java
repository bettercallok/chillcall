package com.example;

public class AuthService {
    public boolean isAdmin(String role) {
        return "admin".equals(role); // Use .equals for value comparison, not ==, as strings from DB are distinct objects
    }
}
