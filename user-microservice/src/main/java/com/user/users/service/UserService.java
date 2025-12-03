package com.user.users.service;

import com.nadhem.users.register.RegistationRequest;
import com.user.users.entities.Role;
import com.user.users.entities.User;

import java.util.List;

public interface UserService {
    User saveUser(User user);
    User findUserByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
    List<User> findAllUsers();
    User registerUser(RegistationRequest request);
    User validateToken(String code);
}