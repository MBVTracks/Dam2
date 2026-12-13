package org.example.springloginregistroactivmb.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.springloginregistroactivmb.common.utils.Constants;
import org.example.springloginregistroactivmb.filters.SessionFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.security.Key;

@Component
public class TokenFilter extends OncePerRequestFilter {
    private Logger logger = LoggerFactory.getLogger(SessionFilter.class);

    private Key key;
    private final JwtService jwtService;

    //Se valida mediante una clase en el paquete utils/commons.
    public TokenFilter(@Qualifier("JWT") Key key, JwtService jwtService) {
        this.key = key;
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        logger.info(Constants.SESSION_FILTER);
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);

        try {
            final String token = header.split(" ")[1].trim();
            String validate = jwtService.validateToken(token);
        } catch (Exception exception) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, Constants.UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request)
            throws ServletException {
        String path = request.getRequestURI();
        switch (path) {
            case Constants.LOGIN2, Constants.REGISTER, Constants.ACTIVATION -> {
                return true;
            }
        }

        return false;
    }
}
