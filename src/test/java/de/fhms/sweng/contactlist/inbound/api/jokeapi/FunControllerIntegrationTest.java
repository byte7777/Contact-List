package de.fhms.sweng.contactlist.inbound.api.jokeapi;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import de.fhms.sweng.contactlist.inbound.externalApi.FunController;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.JokeApi.JokeService;

@ExtendWith(MockitoExtension.class)
@SpringBootTest
@ActiveProfiles("test")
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

    //TODO!!
  /*   @Test
    void getJoke_ReturnsJokeString() throws Exception {
        // Arrange
        String expectedJoke = "Warum können Geister so schlecht lügen? Weil man durch sie hindurchsieht!";
        when(jokeService.getRandomJoke()).thenReturn(expectedJoke);

        // Act & Assert
        mockMvc.perform(MockMvcRequestBuilders.get("/rest/fun/joke"))
                .andExpect(status().isOk())
                .andExpect(content().string(expectedJoke));
    } */
}

