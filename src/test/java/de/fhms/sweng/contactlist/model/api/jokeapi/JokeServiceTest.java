package de.fhms.sweng.contactlist.model.api.jokeapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import de.fhms.sweng.contactlist.inbound.externalApi.JokeDTO;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.JokeService;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.WitzApiClient;
import feign.RetryableException;
@Disabled
@ExtendWith(MockitoExtension.class)
class JokeServiceTest {

    @Mock
    private WitzApiClient witzApiClient;
    @Mock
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
