package org.example.tliasutils.util;


import com.aliyuncs.auth.SHA256withRSASigner;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.Map;

public class JWTUtil {
    private static final String SECRET_KEY = "5ZOm5ram5Yeg5ZOm5ram5Yeg5ZOm5ram5Y";
    private static final long EXPIRE_TIME = 36 * 1000 * 1000;

    public static String generateJWTToken(Map<String,Object> claims) throws UnsupportedEncodingException {
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(SHA256withRSASigner.ENCODING));

        return Jwts.builder()
                .setClaims(claims)                // 存入用户信息（id、name等）
                .setIssuedAt(new Date())          // 签发时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME)) // 过期时间
                .signWith(key)                    // 签名
                .compact();
    }

    public static Claims parseToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
