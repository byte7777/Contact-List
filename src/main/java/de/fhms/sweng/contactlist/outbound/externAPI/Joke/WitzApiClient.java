package de.fhms.sweng.contactlist.outbound.externAPI.Joke;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import de.fhms.sweng.contactlist.inbound.externalApi.JokeDTO;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.WitzApiClientFallbackImpl;

/**
 * Feign client interface for interacting with the Witz API.
 * Provides methods to fetch random jokes from the external API.
 */
@FeignClient(
    name = "witzapiClient",
    url = "https://witzapi.de",
    fallback = WitzApiClientFallbackImpl.class
)
public interface WitzApiClient {

    Logger logger = LoggerFactory.getLogger(WitzApiClient.class);

    /**
     * Fetches a random joke from the Witz API.
     *
     * @return a {@link JokeDTO} containing the joke details
     */
    @GetMapping(value = "/api/joke", produces = "application/json")
    JokeDTO[] getRandomJoke();
}