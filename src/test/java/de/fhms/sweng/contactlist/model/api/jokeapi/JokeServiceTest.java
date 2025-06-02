package de.fhms.sweng.contactlist.model.api.jokeapi;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import de.fhms.sweng.contactlist.inbound.externalApi.JokeDTO;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.JokeService;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.WitzApiClient;
import feign.RetryableException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class JokeServiceTest {

    @Mock
    private WitzApiClient witzApiClient;

    private JokeService jokeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        jokeService = new JokeService(witzApiClient);
    }

    @Test
    void testGetRandomJokeSuccess() {
        // Arrange
        JokeDTO mockJoke = new JokeDTO();
        mockJoke.setFact("Warum können Geister so schlecht lügen? Weil man durch sie hindurchsieht!");
        when(witzApiClient.getRandomJoke()).thenReturn(mockJoke);

        // Act
        String result = jokeService.getRandomJoke();

        // Assert
        assertEquals("Warum können Geister so schlecht lügen? Weil man durch sie hindurchsieht!", result);
    }

    @Test
    void testGetRandomJokeReturnsNull() {
        // Arrange
        when(witzApiClient.getRandomJoke()).thenReturn(null);

        // Act
        String result = jokeService.getRandomJoke();

        // Assert
        assertEquals("Kein Witz gefunden!", result);
    }

    @Test
    void testGetRandomJokeThrowsRetryableException() {
        // Arrange
        RetryableException exception = mock(RetryableException.class);
        when(witzApiClient.getRandomJoke()).thenThrow(exception);

        // Act & Assert
        assertThrows(RetryableException.class, () -> jokeService.getRandomJoke());
    }
}
