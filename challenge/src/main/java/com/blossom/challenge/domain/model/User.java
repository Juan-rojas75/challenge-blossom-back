package com.blossom.challenge.domain.model;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String username;
    private String password; // en la capa de aplicación se codifica antes de guardar
    private String role;

    public User(Long id, String username, String password, String role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
    }

}
