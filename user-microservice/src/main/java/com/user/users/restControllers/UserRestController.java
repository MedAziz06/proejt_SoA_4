package com.user.users.restControllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.nadhem.users.register.RegistationRequest;
import com.user.users.entities.User;  // ✅ CORRIGÉ : com.user au lieu de com.nadhem
import com.user.users.service.UserService;  // ✅ CORRIGÉ : com.user au lieu de com.nadhem

@RestController
@CrossOrigin(origins = "*")
public class UserRestController {
    
    @Autowired
    UserService userService;
    
    @GetMapping("all")
    public List<User> getAllUsers() {
        return userService.findAllUsers();
    }

    @PostMapping("/register")
    public User registerUser(@RequestBody RegistationRequest request) {
        return userService.registerUser(request);
    }

    @GetMapping("/verifyEmail/{token}")
    public User verifyEmail(@PathVariable("token") String token) {
        return userService.validateToken(token);
    }
}