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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.IOException;
import jakarta.annotation.PostConstruct;

/**
 * Component responsible for creating JWT tokens and loading the RSA private key used for signing.
 */
@Component
public class JwtProvider {

    private static final Logger LOGGER = LoggerFactory.getLogger(JwtProvider.class);

    @Value("${security.jwt.token.expire-length:3600000000000}") //3600000 TODO CHANGE
    private long validityTime;

   //TODO change 
    private PrivateKey privateKey;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private Environment env;
    
    /**
     * Initializes the JwtProvider by loading the signing key unless the test profile is active.
     * Throws an IllegalStateException if the key cannot be loaded.
     */
    /*  @PostConstruct
     public void init() {
        try {
            // Load key depending on profile
            if (isTestProfileActive()) {
                LOGGER.warn("Test profile detected, signing key will NOT be loaded.");
                return;
            }
            loadSigningKeys();
        } catch (Exception e) {
            throw new IllegalStateException("Error loading JWT signing key", e);
        }
    } */

    /**
     * Checks if the 'test' profile is active.
     *
     * @return true if the test profile is active, false otherwise
     */
  /*   private boolean isTestProfileActive() {
        return env.getActiveProfiles() != null &&
                java.util.Arrays.asList(env.getActiveProfiles()).contains("test");
    } */
    
    /**
     * Loads the RSA private key from the classpath resource 'privateKey'.
     *
     * @throws IOException              if reading the key file fails
     * @throws NoSuchAlgorithmException if the RSA algorithm is not available
     * @throws InvalidKeySpecException  if the key specification is invalid
     * @throws java.io.IOException 
     */
    @PostConstruct
    protected void loadSigningKeys() throws IOException, NoSuchAlgorithmException, InvalidKeySpecException, java.io.IOException {
        LOGGER.debug("Loading RSA private key from classpath resource 'private_key.pem'");
        //read privateKey
    InputStream inputStream = new ClassPathResource("private_key.pem").getInputStream();
    String key = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
    key = key.replaceAll("-----BEGIN (.*)-----", "")
             .replaceAll("-----END (.*)-----", "")
             .replaceAll("\\s", "");
        byte[] encodedPrivateKey = Base64.getDecoder().decode(key);

        //encode privateKey
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encodedPrivateKey);
        this.privateKey = keyFactory.generatePrivate(privateKeySpec);
        LOGGER.debug("RSA private key loaded successfully");
    } 

    /**
     * Creates a JWT token containing user details.
     *
     * @param id        the user's ID
     * @param firstname the user's first name
     * @param lastname  the user's last name
     * @param email     the user's email address
     * @return the signed JWT as a string
     */
    public String createJwt(int id, String email, Role role) {
        LOGGER.debug("Creating JWT for user with id: {}, email: {}, role: {}", id, email, role);
        //Claims 
       /*  Claims claims = new Claims(); //new claim obj has to be cast see docu from jjwt (!)
        claims.setSubject(email);
        //add claims
        claims.put("id", id);
        claims.put("role", role); 
        System.out.println("Creating JWT with:");
        System.out.println("id: " + id);
        System.out.println("email: " + email);
        System.out.println("role: " + role);
        System.out.println("privateKey: " + privateKey);
        */
       Map<String, Object> claims = new HashMap<>();
        claims.put("id", id);
        System.out.println("id: " + id);
        claims.put("role", role);
        System.out.println("role: " + role);
        claims.put("sub", email);
         System.out.println("email: " + email);

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityTime);
        

        return Jwts.builder()
                .claims(claims)
                .issuedAt(now)
                .expiration(validity)
                .signWith(this.privateKey)
                .compact();
    }

/* 
    /**
     * Creates a JWT token containing only the user's email. I guess this is dead code ?? //TODO
     *
     * @param email the user's email address
     * @return the signed JWT as a string
     */
    /*
    public String createJwt(String email, Role role) {
        LOGGER.debug("Creating JWT for user with email: {}, role: {}", email, role);
        final Claims claims = (Claims) Jwts.claims();  //new claim obj has to be cast see docu from jjwt (!)
        User user = userRepository.findByEmail(email);
        int id = user.getId();

        claims.put("id", id);
        claims.put("role", role);

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityTime);

        return Jwts.builder()
                .subject(email)
                .claims(claims)
                .issuedAt(now)
                .expiration(validity)
                .signWith(privateKey)
                .compact();
    }*/
}
