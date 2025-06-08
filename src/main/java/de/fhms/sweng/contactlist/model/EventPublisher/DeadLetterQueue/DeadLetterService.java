package de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue.DeadLetterEventDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.Event.RequiredArgsConstructor;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;

/**
 * Service for managing Dead Letter Queue events.
 * Provides methods to list unresolved events, resend events, and delete events.
 */
@Service
@RequiredArgsConstructor
public class DeadLetterService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DeadLetterService.class);

    @Autowired
    private DeadLetterRepository deadLetterRepository;
    @Autowired
    private RabbitTemplate rabbitTemplate;

    /**
     * Retrieves all unresolved dead letter events.
     *
     * @return List of unresolved DeadLetterEventDTOs.
     */
    public List<DeadLetterEventDTO> getUnresolvedEvents() {
        LOGGER.trace("Fetching unresolved dead letter events");
        List<DeadLetterEvent> list = deadLetterRepository.findByResolvedFalse();
        return createDTOList(list);
    }

    /**
     * Resends a dead letter event by its UUID.
     * If successful, marks the event as resolved.
     *
     * @param id The UUID of the dead letter event to resend.
     * @throws NotFoundException If the event is not found.
     * @throws RuntimeException If resending fails due to AMQP issues.
     */
    public void resendEvent(int id) {
        LOGGER.trace("Attempting to resend dead letter event with ID {}", id);
        DeadLetterEvent event = deadLetterRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found"));

        try {
            rabbitTemplate.convertAndSend(
                    "usermanger.events.exchange",
                    event.getEventType().toString(),
                    event.getPayload()
            );
            LOGGER.trace("Event with ID {} resent successfully", id);

            event.setResolved(true);
            deadLetterRepository.save(event);
            LOGGER.trace("Event with ID {} marked as resolved", id);

        } catch (AmqpException e) {
            LOGGER.error("Failed to resend event with ID {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Retry failed: " + e.getMessage(), e);
        }
    }

    /**
     * Deletes a dead letter event by its UUID.
     *
     * @param id The ID of the dead letter event to delete.
     */
    public void deleteEvent(int id) {
        LOGGER.trace("Deleting dead letter event with ID {}", id);
        deadLetterRepository.deleteById(id);
        LOGGER.trace("Deleted dead letter event with ID {}", id);
    }

    /**
     * Maps a DeadLetterEvent entity to a DeadLetterEventDTO.
     *
     * @param entity The DeadLetterEvent entity.
     * @return The mapped DeadLetterEventDTO.
     */
    private DeadLetterEventDTO createDTO(DeadLetterEvent entity) {
        DeadLetterEventDTO dto = new DeadLetterEventDTO();
        dto.setId(entity.getId());
        dto.setAggregateId(entity.getAggregateId());
        dto.setEventType(entity.getEventType());
        dto.setPayload(entity.getPayload());
        dto.setFailedAt(entity.getFailedAt());
        dto.setErrorMessage(entity.getErrorMessage());
        dto.setResolved(entity.isResolved());
        return dto;
    }

    /**
     * Maps a list of DeadLetterEvent entities to a list of DeadLetterEventDTOs.
     *
     * @param entityList The list of DeadLetterEvent entities.
     * @return The list of mapped DeadLetterEventDTOs.
     */
    private List<DeadLetterEventDTO> createDTOList(List<DeadLetterEvent> entityList) {
        List<DeadLetterEventDTO> dtoList = new ArrayList<>();
        for (DeadLetterEvent entity: entityList) {
            DeadLetterEventDTO newDTO = createDTO(entity);
            dtoList.add(newDTO);
        }
        return dtoList;
    }

    /**
     * Maps a DeadLetterEventDTO to a DeadLetterEvent entity.
     *
     * @param dto The DeadLetterEventDTO.
     * @return The mapped DeadLetterEvent entity.
     */
    private DeadLetterEvent createEntity(DeadLetterEventDTO dto) {
        DeadLetterEvent entity = new DeadLetterEvent();
        entity.setId(dto.getId());
        entity.setAggregateId(dto.getAggregateId());
        entity.setEventType(dto.getEventType());
        entity.setPayload(dto.getPayload());
        entity.setFailedAt(dto.getFailedAt());
        entity.setErrorMessage(dto.getErrorMessage());
        entity.setResolved(dto.isResolved());
        return entity;
    }
}


