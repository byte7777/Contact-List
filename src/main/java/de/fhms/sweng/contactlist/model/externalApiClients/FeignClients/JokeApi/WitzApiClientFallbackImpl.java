package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import de.fhms.sweng.contactlist.inbound.externalApi.JokeDTO;
import de.fhms.sweng.contactlist.outbound.externAPI.Joke.WitzApiClient;

/**
 * Fallback implementation for the {@link WitzApiClient}.
 * This class provides a default response when the Witz API is unavailable.
 */
//@Component
public class WitzApiClientFallbackImpl implements WitzApiClient {

    private static final Logger logger = LoggerFactory.getLogger(WitzApiClientFallbackImpl.class);

    
    private final Throwable cause;

    /**
     * Constructor for WitzApiClientFallbackImpl.
     *
     * @param cause the exception that caused the fallback to be triggered
     */
    public WitzApiClientFallbackImpl(Throwable cause) {
        this.cause = cause;
    }

    /**
     * Provides a fallback joke when the Witz API is unavailable.
     *
     * @return a {@link JokeDTO} containing a default joke
     */
    @Override
    public JokeDTO[] getRandomJoke() {
        logger.warn("Fallback triggered for getRandomJoke due to: {}", cause != null ? cause.getMessage() : "Unknown error");
        JokeDTO joke = new JokeDTO();
        joke.setText("Chuck Norris kann eine NullPointerException dereferenzieren.");
        JokeDTO[] fallbackJoke = new JokeDTO[] { joke };
        logger.info("Returning fallback joke: {}", joke.getText());
        return fallbackJoke;
    }
}