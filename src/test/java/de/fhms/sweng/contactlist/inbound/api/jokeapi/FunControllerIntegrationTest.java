package de.fhms.sweng.contactlist.inbound.api.jokeapi;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import de.fhms.sweng.contactlist.inbound.externalApi.FunController;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.JokeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.boot.test.context.SpringBootTest;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
class FunControllerIntegrationTest {

    private MockMvc mockMvc;

    @Mock
    private JokeService jokeService;

    @InjectMocks
    private FunController funController;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(funController).build();
    }

    @Test
    void getJoke_ReturnsJokeString() throws Exception {
        // Arrange
        String expectedJoke = "Warum können Geister so schlecht lügen? Weil man durch sie hindurchsieht!";
        when(jokeService.getRandomJoke()).thenReturn(expectedJoke);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get("/rest/fun/joke"))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedJoke));
    }
}

