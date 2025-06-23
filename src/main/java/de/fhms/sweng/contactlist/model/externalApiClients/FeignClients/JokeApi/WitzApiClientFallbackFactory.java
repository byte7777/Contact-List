package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;


import de.fhms.sweng.contactlist.inbound.externalApi.JokeDTO;
import de.fhms.sweng.contactlist.model.Exception.ExternalApiRuntimeException;
import de.fhms.sweng.contactlist.outbound.externAPI.Joke.WitzApiClient;
import feign.FeignException;
import feign.RetryableException;

/**
 * Fallback factory for the {@link WitzApiClient}.
 * Provides a fallback implementation for handling errors when the Witz API is unavailable.
 */
//@Component
public class WitzApiClientFallbackFactory implements FallbackFactory<WitzApiClient> {

    private static final Logger logger = LoggerFactory.getLogger(WitzApiClientFallbackFactory.class);

    /**
     * Creates a fallback implementation of {@link WitzApiClient}.
     *
     * @param cause the exception that caused the fallback to be triggered
     * @return a fallback implementation of {@link WitzApiClient}
     */
    @Override
    public WitzApiClient create(Throwable cause) {
        logger.warn("Fallback factory triggered due to: {}", cause != null ? cause.getMessage() : "Unknown error");

        return new WitzApiClient() {
            @Override
            public JokeDTO[] getRandomJoke() {
                if (
                    cause instanceof RetryableException ||                             // e.g., Network errors, Timeouts
                    (cause instanceof FeignException.ServiceUnavailable) ||           // 503 - Service not available
                    (cause instanceof FeignException.BadGateway) ||                   // 502 - Gateway Error
                    (cause instanceof FeignException.GatewayTimeout) ||               // 504 - Gateway Timeout
                    (cause instanceof FeignException.InternalServerError)             // 500 - Server errors
                ) {
                    logger.error("Critical error occurred while calling Witz API: {}", cause.getMessage());
                    // Throw RuntimeException for global exception handler
                    throw new ExternalApiRuntimeException("Witz-API is not available", cause);
                }

                logger.info("Returning fallback joke due to non-critical error.");
                JokeDTO fallbackJoke = new JokeDTO();
                fallbackJoke.setText("Fallback-Witz: Warum können Java-Entwickler keine Witze erzählen? Weil sie keinen Sinn für Syntax haben.");
                logger.info("Fallback joke: {}", fallbackJoke.getText());
                return new JokeDTO[] { fallbackJoke };
            }
        };
    }
}