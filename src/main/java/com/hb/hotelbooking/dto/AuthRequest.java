package com.hb.hotelbooking.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AuthRequest {
    private String username;
    private String email;
    private String password;
}

