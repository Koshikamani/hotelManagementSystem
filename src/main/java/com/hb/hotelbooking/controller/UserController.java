package com.hb.hotelbooking.controller;
import com.hb.hotelbooking.model.User;
import com.hb.hotelbooking.service.UserService;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;


    public UserController(UserService service) {
        this.service = service;
    }



    @PreAuthorize("#id.toString() == authentication.name or hasRole('ADMIN')")
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user, Authentication authentication) {
        return service.updateUser(id, user);
    }


    @PreAuthorize("#id.toString() == authentication.name or hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id,Authentication authentication) {
        service.deleteUser(id);
        return "User deleted";
    }

    @PreAuthorize("#id.toString() == authentication.name or hasRole('ADMIN')")
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id,Authentication authentication) {
        return service.getUser(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<User> getUsers() {
        return service.getUsers();
    }
}

