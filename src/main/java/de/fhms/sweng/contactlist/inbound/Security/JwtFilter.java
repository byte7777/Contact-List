package de.fhms.sweng.contactlist.inbound.Security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Filter for processing JWT authentication on incoming HTTP requests.
 * Validates JWT tokens, sets the authentication in the security context if valid,
 * and skips authentication for registration and login endpoints.
 */
public class JwtFilter extends OncePerRequestFilter {
    
    @Autowired
    private final JwtValidator jwtValidator;

    public JwtFilter(JwtValidator jwtValidator) {
        this.jwtValidator = jwtValidator;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String path = request.getRequestURI();

        if (path.equals("/rest/users/register") ||
            path.equals("/rest/users/login") ||
            path.equals("/users/register") ||
            path.equals("/users/login")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = jwtValidator.resolveToken(request);

        try {
            if (token != null && jwtValidator.isValidJWT(token)) {
                Authentication auth = jwtValidator.getAuthentication(token);
                SecurityContextHolder.getContext().setAuthentication(auth);
            } else {
                // Optional: log only in debug mode, or skip this entirely
                // log.debug("No Bearer token found or token invalid");
            }
        } catch (Exception e) {
            SecurityContextHolder.clearContext();
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);
    }
}