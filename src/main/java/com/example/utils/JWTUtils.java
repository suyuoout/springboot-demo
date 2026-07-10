package com.example.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;

public class JWTUtils {

    // 密钥
    private static final String SIGN = "campus_market";

    /**
     * 生成token
     */
    public static String createToken(String userId){

        return JWT.create()
                .withAudience(userId)
                .withExpiresAt(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000))
                .sign(Algorithm.HMAC256(SIGN));

    }

}