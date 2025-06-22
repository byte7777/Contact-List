package de.fhms.sweng.contactlist.inbound.Security;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.IOException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Component responsible for validating JWT tokens and extracting user information.
 * Loads the RSA public key for signature verification and provides methods to:
 * <ul>
 *   <li>Resolve JWT tokens from HTTP requests</li>
 *   <li>Validate JWT tokens</li>
 *   <li>Extract user details (email, id, role) from JWT tokens</li>
 *   <li>Build Spring Security Authentication objects from JWT tokens</li>
 * </ul>
 */
@Component
public class JwtValidator {

    // private String secretKey;
    private PublicKey publicKey;

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    /**
     * Retrieves JWT from HTTP-Header 'Authorization'.
     *
     * @param req the HTTP servlet request
     * @return JWT as String without prefix, or null if not present
     */
    public String resolveToken(HttpServletRequest req) {
        LOGGER.trace("Resolving token from HTTP request header");
        String bearerToken = req.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            LOGGER.debug("Bearer token found and resolved");
            return bearerToken.substring(7);
        }
        LOGGER.debug("No Bearer token found in request header");
        return null;
    }

    /**
     * Loads the RSA public key from the classpath resource 'public_key.pem'.
     * This method is called after the bean is constructed.
     *
     * @throws NoSuchAlgorithmException if the RSA algorithm is not available
     * @throws IOException if reading the key file fails
     * @throws InvalidKeySpecException if the key specification is invalid
     */
    @PostConstruct
    protected void loadSigningKeys() throws NoSuchAlgorithmException, IOException, InvalidKeySpecException, java.io.IOException {
        LOGGER.trace("Loading RSA public key from classpath resource 'public_key.pem'");
        // Read public key
        InputStream inputStream = new ClassPathResource("public_key.pem").getInputStream();
        String key = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        key = key.replace("-----BEGIN PUBLIC KEY-----", "")
             .replace("-----END PUBLIC KEY-----", "")
             .replaceAll("\\s+", "");
        byte[] encodedPublicKey = Base64.getDecoder().decode(key);

        // Encode publicKey
        X509EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(encodedPublicKey);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        this.publicKey = keyFactory.generatePublic(publicKeySpec);
        LOGGER.debug("RSA public key loaded successfully");
    }  

    /**
     * Validates the given JWT token using the loaded public key.
     *
     * @param jwt the JWT token to validate
     * @return true if the token is valid, otherwise throws a SecurityException
     * @throws SecurityException if the token is invalid or expired
     */
    public boolean isValidJWT(String jwt) {
        LOGGER.trace("Validating JWT");
        try {
            Jwts.parser()
                    .verifyWith(publicKey)
                    .build()
                    .parseSignedClaims(jwt);
            LOGGER.debug("JWT is valid");
            return true;
        } catch (ExpiredJwtException | UnsupportedJwtException| MalformedJwtException |
                SignatureException | IllegalArgumentException e) {
            LOGGER.info("Token rejected because " + e.getMessage());
            throw new SecurityException("JWT invalid");
        }
    }

    /**
     * Derives a Spring Security Authentication object from the given JWT.
     * Loads user details using the email extracted from the token.
     *
     * @param jwt the JWT token
     * @return an Authentication object for the user
     * @throws SecurityException if the role is missing or invalid
     */
    public Authentication getAuthentication(String jwt) {
        LOGGER.trace("Getting Authentication object from JWT");
        String role = getUserRole(jwt);
        if (role != null) {
            LOGGER.debug("Role '{}' extracted from JWT", role);
            UserDetails userDetails = userDetailsService.loadUserByUsername(getUserEmail(jwt));
            // Get authorities from UserDetails (not an empty list!)
            return new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
            );
        }
        LOGGER.error("Role is null in this jwt: {} ", jwt);
        throw new SecurityException("Error in creating JWT");
    }

    /**
     * Extracts the user's email from a JWT.
     *
     * @param jwt the JWT token
     * @return the user's email address
     */
    public String getUserEmail(String jwt) {
        LOGGER.trace("Extracting user email from JWT");
        final Jws<Claims> token = Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(jwt);
        final Claims payload = token.getPayload();
        String email = payload.getSubject();
        LOGGER.debug("Extracted email '{}' from JWT", email);
        return email;
    }

    /**
     * Extracts the user's id from a JWT.
     *
     * @param jwt the JWT token
     * @return the user's id as an integer
     */
    public int getUserId(String jwt) {
        LOGGER.trace("Extracting user id from JWT");
        final Jws<Claims> token = Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(jwt);
        final Claims payload = token.getPayload();
        int id = payload.get("id", Integer.class); 
        LOGGER.debug("Extracted user id '{}' from JWT", id);
        return id;
    }   

    /**
     * Extracts the user's role from a JWT.
     *
     * @param jwt the JWT token
     * @return the user's role as a string
     */
    public String getUserRole(String jwt) {
        LOGGER.trace("Extracting user role from JWT");
        final Jws<Claims> token = Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(jwt);
        final Claims payload = token.getPayload();
        String role = payload.get("role", String.class); 
        LOGGER.debug("Extracted user role '{}' from JWT", role);
        return role;
    }   
}