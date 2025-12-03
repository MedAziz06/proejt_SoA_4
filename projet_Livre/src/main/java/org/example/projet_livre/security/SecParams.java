package org.example.projet_livre.security;

public interface SecParams {
    long EXP_TIME = 10 * 24 * 60 * 60 * 1000; // 10 jours
    String SECRET = "mySecretKey@2024"; // IMPORTANT: Doit être identique au microservice users
    String PREFIX = "Bearer ";
}