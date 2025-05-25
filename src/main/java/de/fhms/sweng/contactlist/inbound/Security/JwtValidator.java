package de.fhms.sweng.contactlist.inbound.Security;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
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

    @PostConstruct
    protected void loadSigningKeys() throws NoSuchAlgorithmException, IOException, InvalidKeySpecException, java.io.IOException {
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
    }  

    public boolean isValidJWT(String jwt) {
        try {
            Jwts.parser()
                    .verifyWith(publicKey)
                    .build()
                    .parseSignedClaims(jwt);
            return true;

            /* mainly this ex: ExpiredJwtException | UnsupportedJwtException| MalformedJwtException |
                SignatureException | IllegalArgumentException */
        } catch (ExpiredJwtException | UnsupportedJwtException| MalformedJwtException |
                SignatureException | IllegalArgumentException e) { //SignatureException was deprecated changed the import to import io.jsonwebtoken.security.SignatureException;
            LOGGER.info("Token rejected because " + e.getMessage());
            throw new NotFoundException("JWT invalid");
        }
    
    }
 

     /**
     * Derives Authentication object from JWT.
     * @param jwt
     * @return
     */
    public Authentication getAuthentication(String jwt) {
        return new UsernamePasswordAuthenticationToken(getUserEmail(jwt), null); //TODO 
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

    /**
     * Extracts the user's id from a JWT.
     * @param jwt
     * @return
     */
    public int getUserId(String jwt) {
        final Jws<Claims> token = Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(jwt);
        final Claims payload = token.getPayload();
    
        return payload.get("id", Integer.class); 
    }   

     /**
     * Extracts the user's role from a JWT.
     * @param jwt
     * @return
     */
    public String getUserRole(String jwt) {
        final Jws<Claims> token = Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(jwt);
        final Claims payload = token.getPayload();
    
        return payload.get("role", String.class); 
    }   
}

