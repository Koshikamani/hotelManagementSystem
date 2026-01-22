package com.hb.hotelbooking.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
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
    protected void doFilterInternal(HttpServletRequest req,
                                    HttpServletResponse res,
                                    FilterChain chain)
            throws ServletException, IOException {

        try{
        if (req.getCookies() != null) {
            for (Cookie c : req.getCookies()) {
                if ("access_token".equals(c.getName())) {

                    var claims = jwtUtil.parse(c.getValue());

                    String userId = claims.getSubject();
                    String role = claims.get("role", String.class);

                    var authorities = List.of(
                            new SimpleGrantedAuthority(role)
                    );
                    System.out.println("JWT role claim = " + role);
                    System.out.println("Authorities = " + authorities);


                    var auth = new UsernamePasswordAuthenticationToken(
                            userId, null, authorities
                    );

                    SecurityContextHolder.getContext()
                            .setAuthentication(auth);
                    break;//stop after token found
                }
            }
        }}
        catch (Exception e){
            SecurityContextHolder.clearContext();
        }

        chain.doFilter(req, res);
    }
}
