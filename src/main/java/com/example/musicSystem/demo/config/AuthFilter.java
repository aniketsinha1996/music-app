package com.example.musicSystem.demo.config;


import com.example.musicSystem.demo.entity.User;
import com.example.musicSystem.demo.service.AuthService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class AuthFilter implements Filter {
    @Autowired private AuthService authService;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String token = request.getHeader("X-Auth-Token");
        if (token != null && !token.isEmpty()) {
            User u = authService.findByToken(token);
            if (u != null) {
                request.setAttribute("currentUser", u);
            }
        }
        chain.doFilter(req, res);
    }
}
