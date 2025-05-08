package de.fhms.sweng.contactlist.inbound.Security;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.apache.commons.io.IOUtils;


import java.io.IOException;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Date;

/**
 * Component responsible for creating JWT tokens and loading the RSA private key used for signing.
 */
@Component
public class JwtProvider {

    @Value("${security.jwt.token.expire-length:3600000}")
    private long validityTime;

    private PrivateKey privateKey;

    /**
     * Loads the RSA private key from the classpath resource 'privateKey'.
     *
     * @throws IOException              if reading the key file fails
     * @throws NoSuchAlgorithmException if the RSA algorithm is not available
     * @throws InvalidKeySpecException  if the key specification is invalid
     */
    @PostConstruct
    protected void loadSigningKeys() throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
        //read privateKey
        InputStream inputStream = new ClassPathResource("privateKey").getInputStream();
        byte[] encodedPrivateKey = IOUtils.toByteArray(inputStream);

        //encode privateKey
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(encodedPrivateKey);
        this.privateKey = keyFactory.generatePrivate(privateKeySpec);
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
    public String createJwt(int id, String firstname, String lastname, String email) {
        final Claims claims = (Claims) Jwts.claims();  //new claim obj has to be cast see docu from jjwt (!)
        claims.put("id", id);
        claims.put("firstname", firstname);
        claims.put("lastname", lastname);
        claims.put("email", email);

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityTime);

        return Jwts.builder()
                .claims(claims)
                .issuedAt(now)
                .expiration(validity)
                .signWith(privateKey)
                .compact();
    }

    /**
     * Creates a JWT token containing only the user's email.
     *
     * @param email the user's email address
     * @return the signed JWT as a string
     */
    public String createJwt(String email) {
        final Claims claims = (Claims) Jwts.claims();  //new claim obj has to be cast see docu from jjwt (!)
        claims.put("email", email);

        Date now = new Date();
        Date validity = new Date(now.getTime() + validityTime);

        return Jwts.builder()
                .claims(claims)
                .issuedAt(now)
                .expiration(validity)
                .signWith(privateKey)
                .compact();
    }
}
