package com.example.securitydemo.config;

import com.example.securitydemo.service.CustomDetailsService;
import com.example.securitydemo.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomDetailsService customDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        String username = null;
        String token = null;

        if(header != null && header.startsWith("Bearer ")){
            token = header.substring(7);
            username = jwtUtil.extractUsername(token);
        }

        // If user not already authenticated
        if (username != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {

            // Load user from database
            UserDetails userDetails =
                    customDetailsService.loadUserByUsername(username);

            // Validate token
            if (jwtUtil.validateToken(token, userDetails.getUsername())) {

                // Create authentication object
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());

                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                // Set authentication in SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // Continue request
        filterChain.doFilter(request, response);
    }
}
//1️⃣ Request comes
//2️⃣ JwtFilter runs
//3️⃣ Extract token
//4️⃣ Extract username
//5️⃣ Load user from DB
//6️⃣ Validate token
//7️⃣ Create Authentication object
//8️⃣ Store in SecurityContext
//9️⃣ Continue to controller
//🔟 Controller executes
//
//If token invalid:
//
//Spring throws 403 Unauthorized.
//
//JWT token = Entry pass 🎫
//JwtFilter = Security guard 👮
//SecurityContext = Allowed list

//JwtFilter extends OncePerRequestFilter and runs for every incoming request. It extracts the JWT token from the
//        Authorization header, validates it, loads user details from the database, and sets the authentication
//object inside SecurityContext so that Spring Security allows access to protected endpoints."