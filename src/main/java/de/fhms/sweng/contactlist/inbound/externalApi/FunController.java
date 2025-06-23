package de.fhms.sweng.contactlist.inbound.externalApi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.JokeService;

/**
 * REST controller for fun-related endpoints.
 * Provides an endpoint to fetch random jokes.
 */
@RestController
@RequestMapping("/rest/fun")
public class FunController {

    private static final Logger logger = LoggerFactory.getLogger(FunController.class);

    private final JokeService jokeService;

    /**
     * Constructor for FunController.
     *
     * @param jokeService the service used to fetch jokes
     */
    public FunController(JokeService jokeService) {
        this.jokeService = jokeService;
    }

    /**
     * Endpoint to fetch a random joke.
     *
     * @return a random joke as a String
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/joke")
    public String getJoke() {
        logger.trace("Received request to fetch a random joke.");
        String joke = jokeService.getRandomJoke();
        logger.trace("Returning joke: {}", joke);
        return joke;
    }
}