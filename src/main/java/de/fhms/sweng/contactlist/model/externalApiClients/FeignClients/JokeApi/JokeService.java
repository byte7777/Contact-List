package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.externalApi.JokeDTO;
import de.fhms.sweng.contactlist.outbound.externAPI.Joke.WitzApiClient;
import feign.RetryableException;

/**
 * Service class for fetching random jokes from an external API.
 * This service uses a Feign client to communicate with the API and includes retry logic.
 */
@Service
public class JokeService {

    private static final Logger logger = LoggerFactory.getLogger(JokeService.class);

    private final WitzApiClient witzApiClient;

    /**
     * Constructor for JokeService.
     *
     * @param witzApiClient the Feign client used to fetch jokes from the external API
     */
    public JokeService(WitzApiClient witzApiClient) {
        this.witzApiClient = witzApiClient;
    }

    /**
     * Fetches a random joke from the external API.
     * If the API call fails, it will retry up to 3 times with a delay between attempts.
     *
     * @return a random joke as a String, or a default message if no joke is found
     */
    @Retryable(include = RetryableException.class,
    maxAttempts = 3,
    backoff = @Backoff(delay = 100, maxDelay = 500))
    public String getRandomJoke() {
        logger.info("Attempting to fetch a random joke from the external API.");
        JokeDTO[] joke = null;
        try {
            joke = witzApiClient.getRandomJoke();
        } catch (RetryableException e) {
            logger.error("Failed to fetch a joke from the API: {}", e.getMessage());
            throw e;
        }
        String result = (joke != null && joke.length > 0 && joke[0] != null) ? joke[0].getText() : "Kein Witz gefunden!";
        logger.info("Fetched joke: {}", result);
        return result;
    }
}