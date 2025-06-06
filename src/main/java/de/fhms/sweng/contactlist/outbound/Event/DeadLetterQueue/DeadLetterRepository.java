package de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue;

import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.*;

public interface DeadLetterRepository extends JpaRepository<DeadLetterEvent, UUID> {
    List<DeadLetterEvent> findByResolvedFalse();
    List<DeadLetterEvent> findAll();
}