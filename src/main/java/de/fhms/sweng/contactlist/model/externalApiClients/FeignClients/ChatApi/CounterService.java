package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.ChatApi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.MessageCounterEventDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import feign.RetryableException;

@Service
public class CounterService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CounterService.class);

    @Autowired
    private UserRepository userRepository;

    /**
     * Processes a MessageCounterEventDTO by updating the message counter for the specified user.
     * If the user is not found, a NotFoundException is thrown.
     * The counter is given by the eventinfo object, which contains the user ID and the new message counter value.
     * @param eventinfo The event containing the user ID and the new message counter value.
     * @throws NotFoundException if the user with the given ID does not exist.
     */
     
    public void process(MessageCounterEventDTO eventinfo) {
        LOGGER.trace("Started process method for MessageCounterEventDTO: {}", eventinfo);
        int id = eventinfo.getId();
        int newCounter = eventinfo.getMessageCounter();

        LOGGER.debug("Attempting to update message counter for user ID {} to {}", id, newCounter);

        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found"));

        user.setMessageCounter(newCounter);
        userRepository.save(user);

        LOGGER.debug("Successfully updated message counter for user ID {}", id);
    }

}
