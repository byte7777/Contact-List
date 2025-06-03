package de.fhms.sweng.contactlist.inbound.Security;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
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

@Component
public class JwtValidator {

  //  @Value("${security.jwt.token.secret-key}")
   // private String secretKey;
    private PublicKey publicKey;

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

   /**
     * Retrieves JWT from HTTP-Header 'Authorization'.
     * @param req
     * @return JWT as String withoud previx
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

    @PostConstruct
    protected void loadSigningKeys() throws NoSuchAlgorithmException, IOException, InvalidKeySpecException, java.io.IOException {
        LOGGER.trace("Loading RSA public key from classpath resource 'public_key.pem'");
        //read public key
        InputStream inputStream = new ClassPathResource("public_key.pem").getInputStream();
        String key = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        key = key.replace("-----BEGIN PUBLIC KEY-----", "")
             .replace("-----END PUBLIC KEY-----", "")
             .replaceAll("\\s+", "");
        byte[] encodedPublicKey = Base64.getDecoder().decode(key);

        //encode publicKey
        X509EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(encodedPublicKey);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        this.publicKey = keyFactory.generatePublic(publicKeySpec);
        LOGGER.debug("RSA public key loaded successfully");
    }  

    public boolean isValidJWT(String jwt) {
        LOGGER.trace("Validating JWT");
        try {
            Jwts.parser()
                    .verifyWith(publicKey)
                    .build()
                    .parseSignedClaims(jwt);
            LOGGER.debug("JWT is valid");
            return true;

            /* mainly this ex: ExpiredJwtException | UnsupportedJwtException| MalformedJwtException |
                SignatureException | IllegalArgumentException */
        } catch (ExpiredJwtException | UnsupportedJwtException| MalformedJwtException |
                SignatureException | IllegalArgumentException e) { //SignatureException was deprecated changed the import to import io.jsonwebtoken.security.SignatureException;
            LOGGER.info("Token rejected because " + e.getMessage());
            throw new SecurityException("JWT invalid");
        }
    
    }
 

     /**
     * Derives Authentication object from JWT.
     * @param jwt
     * @return
     */
   public Authentication getAuthentication(String jwt) {
    LOGGER.trace("Getting Authentication object from JWT");
    String role = getUserRole(jwt);
    if (role != null) {
        LOGGER.debug("Role '{}' extracted from JWT", role);
        UserDetails userDetails = userDetailsService.loadUserByUsername(getUserEmail(jwt));
        // Hole Authorities aus UserDetails (nicht: leere Liste!)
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
     * @param jwt
     * @return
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
     * @param jwt
     * @return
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
     * @param jwt
     * @return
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