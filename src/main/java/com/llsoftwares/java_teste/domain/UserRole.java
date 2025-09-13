package com.llsoftwares.java_teste.domain;

public enum UserRole {

    ADMIN("admin"),

    USER("user");

    private String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole(String role) {
        return role;
    }
}
