package com.jvlcode.spring_boot_demo.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
//    private static final String secretKey="DRTzrF1MvvwpDO3P/VjqAmpp0vYSYWdtrccAqGE6Ud4=";
//    private final SecretKey bitKey= Keys.hmacShaKeyFor(secretKey.getBytes());
    private final SecretKey bitKey;
    private final long expiration;

    public JwtUtil(
            @Value("${jwt.secret}") String secretKey,
            @Value("${jwt.expiration}") long expiration) {

        this.bitKey = Keys.hmacShaKeyFor(secretKey.getBytes());
        this.expiration = expiration;
    }



    public String authTokenGenerator(UserDetails userDetails){
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis()+1000*60*60))
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(bitKey,Jwts.SIG.HS256)
                .compact();
    }

//    public Boolean validateToken(String authToken,UserDetails userDetails){
//        return extractUserName(authToken).equals(userDetails.getUsername());
//    }

    public  String extractUserName(String authToken){
       return Jwts.parser()
                .verifyWith(bitKey)
                .build()
                .parseSignedClaims(authToken)
                .getPayload()
                .getSubject();
    }


}
