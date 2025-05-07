package de.fhms.sweng.contactlist.inbound.Security;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.security.PublicKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class JwtValidator {

    @Value("${security.jwt.token.secret-key}")
    private String secretKey;
    private PublicKey publicKey;

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

   /**
     * Retrieves JWT from HTTP-Header 'Authorization'.
     * @param req
     * @return JWT as String withoud previx
     */
    public String resolveToken(HttpServletRequest req) {
        String bearerToken = req.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    public boolean isValidJWT(String token) {
        try {

            Jwts.parser().verifyWith(getDecodedSecretKey()).build().parseSignedClaims(jwt);
            return true;

            } catch (ExpiredJwtException | UnsupportedJwtException| MalformedJwtException |
            SignatureException | IllegalArgumentException e) {
            LOG.info("Token rejected because " + e.getMessage());
            throw new ResourceNotFoundException("JWT invalid");
            }
    }

     /**
     * Derives Authentication object from JWT.
     * @param jwt
     * @return
     */
    public Authentication getAuthentication(String jwt) {
        return new UsernamePasswordAuthenticationToken(getUserEmail(jwt), "", getRoles(jwt));
    }

    /**
     * Extracts the user's email from a JWT.
     * @param jwt
     * @return
     */
    public String getUserEmail(String jwt) {
        final Jws<Claims> token = Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(jwt);
        final Claims payload = token.getPayload();
        return payload.getSubject();
    }
}


