package de.fhms.sweng.contactlist.model.EventConsumer.ChatApi;

import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.MessageCounterEventDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Configuration
public class MessageCounterEventConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(MessageCounterEventConsumer.class);
    @Autowired
    private final UserRepository userRepository;

    public MessageCounterEventConsumer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Bean
    public Consumer<MessageCounterEventDTO> eventPublisher() {
        return eventinfo -> {
            LOGGER.trace("Received MessageCounterEventDTO: {}", eventinfo);
            int id = eventinfo.getId();
            int newCounter = eventinfo.getMessageCounter();

            LOGGER.debug("Updating message counter for user ID {} to {}", id, newCounter);

            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

            user.setMessageCounter(newCounter);
            userRepository.save(user);

            LOGGER.debug("Successfully updated message counter for user ID {}", id);
        };
    }
}
