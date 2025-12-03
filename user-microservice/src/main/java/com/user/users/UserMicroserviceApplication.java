package com.user.users;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.user.users.entities.Role;
import com.user.users.entities.User;
import com.user.users.service.UserService;

@SpringBootApplication
public class UserMicroserviceApplication {
    
    @Autowired
    private UserService userService;
    
    public static void main(String[] args) {
        SpringApplication.run(UserMicroserviceApplication.class, args);
    }
    /* 
    @PostConstruct
    void init_users() {
        // Ajouter les rôles
        userService.addRole(new Role(null, "ADMIN"));
        userService.addRole(new Role(null, "USER"));
        
        // Ajouter les utilisateurs
        userService.saveUser(new User(null, "admin", "admin@example.com", "123", true, null));
        userService.saveUser(new User(null, "nadhem", "nadhem@example.com", "123", true, null));
        userService.saveUser(new User(null, "yassine", "yassine@example.com", "123", true, null));
        
        // Ajouter les rôles aux utilisateurs
        userService.addRoleToUser("admin", "ADMIN");
        userService.addRoleToUser("admin", "USER");
        userService.addRoleToUser("nadhem", "USER");
        userService.addRoleToUser("yassine", "USER");
    }*/
}