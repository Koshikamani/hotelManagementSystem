package com.hb.hotelbooking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
//@AllArgsConstructor
public class AuthResponse {
    private final Long id;
    private final String username;
    private final String email;
    private final String role;
    public AuthResponse(Long id,String username,String email,String role){
        this.id=id;
        this.username=username;
        this.email=email;
        this.role=role;
    }
}
