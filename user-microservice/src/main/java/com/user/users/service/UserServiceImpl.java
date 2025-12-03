package com.user.users.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.nadhem.users.register.RegistationRequest;
import com.user.users.entities.Role;
import com.user.users.entities.User;
import com.user.users.entities.VerificationToken;
import com.user.users.exceptions.EmailAlreadyExistsException;
import com.user.users.exceptions.ExpiredTokenException;
import com.user.users.exceptions.InvalidTokenException;
import com.user.users.repos.RoleRepository;
import com.user.users.repos.UserRepository;
import com.user.users.repos.VerificationTokenRepository;
import com.user.users.util.EmailSender;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import java.util.Optional;
import java.util.Random;

@Transactional
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserRepository userRep;
    
    @Autowired
    private RoleRepository roleRep;
    
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    private VerificationTokenRepository verificationTokenRepo;

    @Autowired
    private EmailSender emailSender;
    
    @Override
    public User saveUser(User user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRep.save(user);
    }
    
    @Override
    public User addRoleToUser(String username, String rolename) {
        User usr = userRep.findByUsername(username);
        Role r = roleRep.findByRole(rolename);
        usr.getRoles().add(r);
        return usr;
    }
    
    @Override
    public Role addRole(Role role) {
        return roleRep.save(role);
    }
    
    @Override
    public User findUserByUsername(String username) {
        return userRep.findByUsername(username);
    }

    @Override
    public List<User> findAllUsers() {
        return userRep.findAll();
    }

    @Override
    public User registerUser(RegistationRequest request) {
        Optional<User> optionalUser = userRep.findByEmail(request.getEmail());
        if (optionalUser.isPresent()) {
            throw new EmailAlreadyExistsException("email déjà existant!");
        }

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
        newUser.setEnabled(false);

        userRep.save(newUser);

        Role defaultRole = roleRep.findByRole("USER");
        List<Role> roles = new ArrayList<>();
        if (defaultRole != null) {
            roles.add(defaultRole);
        }
        newUser.setRoles(roles);

        userRep.save(newUser);

        String code = this.generateCode();
        VerificationToken token = new VerificationToken(code, newUser);
        verificationTokenRepo.save(token);

        // envoyer par email pour valider l'email de l'utilisateur
        sendEmailUser(newUser, token.getToken());

        return newUser;
    }

    @Override
    public User validateToken(String code) {
        VerificationToken token = verificationTokenRepo.findByToken(code);
        if (token == null) {
            throw new InvalidTokenException("Invalid Token");
        }

        User user = token.getUser();
        Calendar calendar = Calendar.getInstance();
        if ((token.getExpirationTime().getTime() - calendar.getTime().getTime()) <= 0) {
            verificationTokenRepo.delete(token);
            throw new ExpiredTokenException("expired Token");
        }

        user.setEnabled(true);
        userRep.save(user);
        return user;
    }

    public String generateCode() {
        Random random = new Random();
        Integer code = 100000 + random.nextInt(900000);
        return code.toString();
    }

    public void sendEmailUser(User u, String code) {
        String emailBody ="Bonjour "+ "<h1>"+u.getUsername() +"</h1>" +
                " Votre code de validation est "+"<h1>"+code+"</h1>";
        emailSender.sendEmail(u.getEmail(), emailBody);
    }
}    