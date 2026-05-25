package org.example.loginapi.DTO;

public class LoginResponse {

    private String name;
    private String message;

    public LoginResponse(String name, String message) {
        this.name = name;
        this.message = message;
    }

    public String getName() {
        return name;
    }

    public String getMessage() {
        return message;
    }
}
