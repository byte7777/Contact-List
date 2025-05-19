package de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue.DeadLetterEventDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.Event.RequiredArgsConstructor;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;


@Service
@RequiredArgsConstructor
public class DeadLetterService {

    private DeadLetterRepository deadLetterRepository;
    private RabbitTemplate rabbitTemplate;

    public List<DeadLetterEventDTO> getUnresolvedEvents() {
        return createDTOList(deadLetterRepository.findByResolvedFalse());
    }

    public void resendEvent(UUID id) {
        DeadLetterEvent event = deadLetterRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found"));

        try {
            rabbitTemplate.convertAndSend(
                    "usermanger.events.exchange",
                    event.getEventType(),
                    event.getPayload()
            );

            event.setResolved(true);
            deadLetterRepository.save(event);

        } catch (AmqpException e) { //if there is a problem is the ex? what ex should i throw??
            throw new RuntimeException("Retry failed: " + e.getMessage(), e);
        }
    }

    public void deleteEvent(UUID id) {
        deadLetterRepository.deleteById(id);
    }

    private DeadLetterEventDTO createDTO(DeadLetterEvent entity) {
        DeadLetterEventDTO dto = new DeadLetterEventDTO();
        dto.setId(entity.getId());
        dto.setAggregateType(entity.getAggregateType());
        dto.setAggregateId(entity.getAggregateId());
        dto.setEventType(entity.getEventType());
        dto.setPayload(entity.getPayload());
        dto.setFailedAt(entity.getFailedAt());
        dto.setErrorMessage(entity.getErrorMessage());
        dto.setResolved(entity.isResolved());
        return dto;
    }

    private List<DeadLetterEventDTO> createDTOList(List<DeadLetterEvent> entityList) {
        List<DeadLetterEventDTO> dtoList = new ArrayList<>();
        for (DeadLetterEvent entity: entityList) {
            DeadLetterEventDTO newDTO = createDTO(entity);
            dtoList.add(newDTO);
        }
        return dtoList;
    }


    private DeadLetterEvent createEntity(DeadLetterEventDTO dto) {
        DeadLetterEvent entity = new DeadLetterEvent();
        entity.setId(dto.getId());
        entity.setAggregateType(dto.getAggregateType());
        entity.setAggregateId(dto.getAggregateId());
        entity.setEventType(dto.getEventType());
        entity.setPayload(dto.getPayload());
        entity.setFailedAt(dto.getFailedAt());
        entity.setErrorMessage(dto.getErrorMessage());
        entity.setResolved(dto.isResolved());
        return entity;
    }
}


