package com.knowledge.back.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TokenService {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Value("${jwt.expiration}")
    private Long expiration;

    private static final String TOKEN_PREFIX = "token:";

    public void saveToken(String token, String userId) {
        String key = TOKEN_PREFIX + userId;
        stringRedisTemplate.opsForValue().set(key, token, expiration, TimeUnit.MILLISECONDS);
    }

    public String getToken(String userId) {
        String key = TOKEN_PREFIX + userId;
        return stringRedisTemplate.opsForValue().get(key);
    }

    public void deleteToken(String userId) {
        String key = TOKEN_PREFIX + userId;
        stringRedisTemplate.delete(key);
    }

    public boolean validateToken(String token, String userId) {
        String storedToken = getToken(userId);
        return storedToken != null && storedToken.equals(token);
    }
}
