package com.backend.trabalhofinal.service;

import com.backend.trabalhofinal.exception.InvalidRefreshTokenException;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RefreshTokenService {
    private final Map<String, String> tokens = new ConcurrentHashMap<>();
    private final SecureRandom random = new SecureRandom();

    public String issue(String username) {
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
        tokens.put(token, username);
        return token;
    }

    public String consume(String token) {
        String username = tokens.remove(token);
        if (username == null) {
            throw new InvalidRefreshTokenException();
        }
        return username;
    }
}
