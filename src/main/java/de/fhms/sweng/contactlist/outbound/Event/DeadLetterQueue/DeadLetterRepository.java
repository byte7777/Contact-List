package de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue;

import java.util.UUID;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.*;

public interface DeadLetterRepository extends JpaRepository<DeadLetterEvent, Integer> {
    List<DeadLetterEvent> findByResolvedFalse();
    List<DeadLetterEvent> findAll();
    Optional<DeadLetterEvent> findById(int id);
}