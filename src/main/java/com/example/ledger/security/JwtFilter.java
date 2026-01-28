package com.example.ledger.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        /*
         How we pass our JWT token ?
         bearer 2u92something
         01234567
         If token is invalid then we will not set the authentication, and we will directly call doFilter
         If token is valid then we will set the authentication and after that we will call do filter method, and it will see authentication is set then it will pass the request
        */
        String authHeader = request.getHeader("Authorization");
        if(authHeader != null&&authHeader.startsWith("Bearer ")){
            String token = authHeader.substring(7);
            // Validate token -> JWT UTIL
            boolean isValid = jwtUtil.isValidToken(token);
            if(!isValid){
                // If token was invalid then I am not setting any authentication and returning filter chain from here itself
                filterChain.doFilter(request, response);
                return;
            }

            // If token is valid then we are setting authentication for filter chain
            String userId = jwtUtil.extractUserId(token);
            List<String> roles=jwtUtil.extractRoles(token);

            List<SimpleGrantedAuthority> authorities = roles.stream()
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                    .toList();

            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(userId, null, authorities);
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
        filterChain.doFilter(request, response);
    }
}
