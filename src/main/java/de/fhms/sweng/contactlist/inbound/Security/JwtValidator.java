package de.fhms.sweng.contactlist.inbound.Security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class JwtValidator {
    @Value("${security.jwt.token.secret-key}")
private String secretKey;

    public String resolveToken(HttpServletRequest httpServletRequest) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resolveToken'");
    }

    public boolean isValidJWT(String token) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isValidJWT'");
    }

    public Authentication getAuthentication(String token) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAuthentication'");
    }

//TODO 
//TODO
//TODO
/* 
public boolean isValidJWT(String jwt) {
try {
Jwts.parser().verifyWith(getDecodedSecretKey()).build().parseSignedClaims(jwt);
return true;
} catch (ExpiredJwtException | UnsupportedJwtException| MalformedJwtException |
SignatureException | IllegalArgumentException e) {
LOG.info("Token rejected because " + e.getMessage());
throw new ResourceNotFoundException("JWT invalid");
}
}
public Authentication getAuthentication(String jwt) {
return new UsernamePasswordAuthenticationToken(
getUserEmail(jwt), "", getRoles(jwt));
*/
}
