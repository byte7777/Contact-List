package de.fhms.sweng.contactlist.inbound.Security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.model.Role;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

/**
 * Component responsible for creating JWT tokens and loading the RSA private key used for signing.
 */
@Component
public class JwtProvider {

    @Value("${security.jwt.token.expire-length:3600000}")
    private long validityTime;

  //  private PrivateKey privateKey;
//TODO ANPASSEN
    private UserRepository userRepository;
    

    /**
     * Loads the RSA private key from the classpath resource 'privateKey'.
     *
     * @throws IOException              if reading the key file fails
     * @throws NoSuchAlgorithmException if the RSA algorithm is not available
     * @throws InvalidKeySpecException  if the key specification is invalid
     */
 /*   @PostConstruct
    protected void loadSigningKeys() throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
        //read privateKey
        InputStream inputStream = new ClassPathResource("privateKey.pem").getInputStream();
        byte[] encodedPrivateKey = IOUtils.toByteArray(inputStream);

        //encode privateKey
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encodedPrivateKey);
        this.privateKey = keyFactory.generatePrivate(privateKeySpec);
    } */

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
        //Claims 
        final Claims claims = (Claims) Jwts.claims()  //new claim obj has to be cast see docu from jjwt (!)
        .subject(email)
        .build();
        //add claims
        claims.put("id", id);
        claims.put("role", role);
       

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityTime);

        return Jwts.builder()
                .claims(claims)
                .issuedAt(now)
                .expiration(validity)
             //   .signWith(privateKey)
                .compact();
    }

    /**
     * Creates a JWT token containing only the user's email.
     *
     * @param email the user's email address
     * @return the signed JWT as a string
     */
    public String createJwt(String email, Role role) {
        final Claims claims = (Claims) Jwts.claims();  //new claim obj has to be cast see docu from jjwt (!)
        User user = userRepository.findByEmail(email);
        int id = user.getId();
        claims.put("id", id);

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityTime);

        return Jwts.builder()
                .subject(email)
                .claims(claims)
                .issuedAt(now)
                .expiration(validity)
             //   .signWith(privateKey)
                .compact();
    }
}
