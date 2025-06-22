package de.fhms.sweng.contactlist.inbound.Security;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.model.Role;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.IOException;
import jakarta.annotation.PostConstruct;

/**
 * Component responsible for creating JWT tokens and loading the RSA private key used for signing.
 * Handles loading the private key from a PEM file and provides methods to generate JWTs for users.
 */
@Component
public class JwtProvider {

    private static final Logger LOGGER = LoggerFactory.getLogger(JwtProvider.class);

    @Value("${security.jwt.token.expire-length:3600000}") // Default: 1 hour
    private long validityTime;

    private PrivateKey privateKey;

    /**
     * Loads the RSA private key from the classpath resource 'private_key.pem'.
     * This method is called after the bean is constructed.
     *
     * @throws IOException              if reading the key file fails
     * @throws NoSuchAlgorithmException if the RSA algorithm is not available
     * @throws InvalidKeySpecException  if the key specification is invalid
     * @throws java.io.IOException      if an I/O error occurs
     */
    @PostConstruct
    protected void loadSigningKeys() throws IOException, NoSuchAlgorithmException, InvalidKeySpecException, java.io.IOException {
        LOGGER.debug("Loading RSA private key from classpath resource 'private_key.pem'");
        try (InputStream inputStream = new ClassPathResource("private_key.pem").getInputStream()) {
            String key = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            LOGGER.trace("Raw private key content loaded from file.");
            key = key.replaceAll("-----BEGIN (.*)-----", "")
                     .replaceAll("-----END (.*)-----", "")
                     .replaceAll("\\s", "");
            LOGGER.trace("Private key PEM headers and whitespace removed.");
            byte[] encodedPrivateKey = Base64.getDecoder().decode(key);
            LOGGER.trace("Private key base64 decoded.");

            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encodedPrivateKey);
            this.privateKey = keyFactory.generatePrivate(privateKeySpec);
            LOGGER.debug("RSA private key loaded and parsed successfully.");
        } catch (Exception e) {
            LOGGER.error("Failed to load RSA private key: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Creates a JWT token containing user details.
     * The token includes the user's ID, role, and email as claims.
     *
     * @param id    the user's ID
     * @param email the user's email address
     * @param role  the user's role
     * @return the signed JWT as a string
     */
    public String createJwt(int id, String email, Role role) {
        LOGGER.debug("Creating JWT for user with id: {}, email: {}, role: {}", id, email, role);

        Map<String, Object> claims = new HashMap<>();
        claims.put("id", id);
        claims.put("role", role);
        claims.put("sub", email);

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityTime);

        LOGGER.trace("JWT claims set: {}", claims);
        LOGGER.trace("JWT issued at: {}, expires at: {}", now, validity);

        String jwt = Jwts.builder()
                .claims(claims)
                .issuedAt(now)
                .expiration(validity)
                .signWith(this.privateKey)
                .compact();

        LOGGER.debug("JWT successfully created for user id: {}", id);
        return jwt;
    }
}