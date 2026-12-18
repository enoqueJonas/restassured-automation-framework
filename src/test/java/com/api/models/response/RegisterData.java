package com.api.models.response;


public class RegisterData {
    private int id;
    private String name;
    private String email;
    private String role;
    private String accessToken;
    private String createAt;

    public RegisterData() {
    }

    public RegisterData(int id, String name, String email, String role, String accessToken, String createAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.accessToken = accessToken;
        this.createAt = createAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }
}
