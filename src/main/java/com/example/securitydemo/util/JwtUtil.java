package com.example.securitydemo.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component //@Component-> Make this class available for dependency injection,@Bean-> Make the method avaibale for DI
public class JwtUtil { // this class creates token , read token , validates token.

    @Value("${jwt.secret}")
    private String secret;  // This is the key used to sign and verify JWT.

    @Value("${jwt.expiration}")
    private long expiration;  // expiration of token

    public String generateToken(String username){

        return Jwts.builder() // this starts building the jwt
                .setSubject(username) // main identity inside token ,We store username inside token,
                .setIssuedAt(new Date()) // token created
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // token expire
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()), SignatureAlgorithm.HS256) // it signs the token ,Token is encrypted with secret key,If someone changes token → signature becomes invalid.
                .compact(); // It builds and returns the complete JWT string.

                // secret.getBytes()
                // Convert secret string to bytes format.

                // HMAC SHA 256 algorithm.
                // It is the algorithm used to sign token.

                // Header.Payload.Signature
    }

    public String extractUsername(String token){  // This method reads username from token.

        return Jwts.parser() //Now we are decoding token.
                .setSigningKey(secret.getBytes()) //Use same secret key to verify signature.
                .build()
                .parseClaimsJws(token) //Parse the token and read its content.
                .getBody() //get payload
                .getSubject(); // get username
    }


    public boolean validateToken(String token, String username){
        return extractUsername(token).equals(username);
    }


}

//What does JwtUtil do?
//"JwtUtil is responsible for generating JWT tokens during login, extracting username from token,
// and validating the token using the secret key and expiration time."