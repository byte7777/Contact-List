package de.fhms.sweng.contactlist.inbound.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

/**
 * Security configuration for the application.
 * Configures authentication, authorization, session management, and security filters.
 * <ul>
 *   <li>Disables CORS and CSRF for stateless REST API.</li>
 *   <li>Configures stateless session management.</li>
 *   <li>Defines public and protected endpoints.</li>
 *   <li>Adds JWT filter for authentication.</li>
 *   <li>Allows H2 console and Swagger UI for development and documentation.</li>
 * </ul>
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    @Autowired
    private JwtValidator jwtValidator;

    /**
     * Provides a password encoder bean using Spring Security's delegating encoder.
     *
     * @return a PasswordEncoder instance
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    /**
     * Constructor for SecurityConfig.
     *
     * @param jwtValidator the JwtValidator used for JWT authentication
     */
    @Autowired
    public SecurityConfig(JwtValidator jwtValidator) {
        this.jwtValidator = jwtValidator;
    }

    /**
     * Configures the authentication manager with a user details service and password encoder.
     *
     * @param userDetailsService the user details service
     * @param passwordEncoder the password encoder
     * @return the AuthenticationManager bean
     */
    @Bean
    public AuthenticationManager authManager(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder); 
        return new ProviderManager(authProvider);
    }
    
    /**
     * Configures the security filter chain for HTTP requests.
     * <ul>
     *   <li>Disables CORS and CSRF protection for stateless REST API.</li>
     *   <li>Allows unauthenticated access to registration, login, Swagger, and H2 console endpoints.</li>
     *   <li>Requires authentication for all other endpoints.</li>
     *   <li>Adds a JWT filter before the username/password authentication filter.</li>
     *   <li>Handles unauthorized access with a 401 error.</li>
     *   <li>Disables frame options for H2 console support.</li>
     * </ul>
     *
     * @param http the HttpSecurity object to configure
     * @return the configured SecurityFilterChain
     * @throws Exception if an error occurs during configuration
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
       return http
        .cors(cors -> cors.disable())
        .csrf(csrf -> csrf.disable())
        .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(registry -> registry
            .requestMatchers("/actuator/**").permitAll()
            .requestMatchers(PathRequest.toH2Console()).permitAll()
            .requestMatchers("/swagger-ui.html").permitAll()
            .requestMatchers("/swagger-ui/**").permitAll()
            .requestMatchers("/v3/api-docs/**").permitAll()
            .requestMatchers("/error").permitAll()
            .requestMatchers("/rest/users/register").permitAll()
            .requestMatchers("/rest/users/login").permitAll()
            .requestMatchers("/users/register").permitAll() //gateway
            .requestMatchers("/users/login").permitAll() //gateway
            .requestMatchers("/rest/user/search/getSimpleUser/**").permitAll()
            .requestMatchers("/rest/user/search/getSimpleUser/email/{email}").permitAll()
           // .requestMatchers("/**/users/register", "/**/users/login").permitAll() //gateway
            .anyRequest().authenticated()
        )
        .exceptionHandling(ex -> ex
            .authenticationEntryPoint((request, response, authException) -> {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
            })
        )
        .addFilterBefore(new JwtFilter(jwtValidator), UsernamePasswordAuthenticationFilter.class)
        .headers(headers -> headers.frameOptions(frame -> frame.disable())) // H2 console allows iFrames
    .build();
    } 
}