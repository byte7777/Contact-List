package de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.*;

/**
 * Repository interface for accessing {@link DeadLetterEvent} entities in the database.
 * Provides methods to find unresolved dead letter events, all events, and events by ID.
 */
public interface DeadLetterRepository extends JpaRepository<DeadLetterEvent, Integer> {

    /**
     * Finds all dead letter events that have not been resolved.
     * @return a list of unresolved DeadLetterEvent entities
     */
    List<DeadLetterEvent> findByResolvedFalse();

    /**
     * Finds all dead letter events.
     * @return a list of all DeadLetterEvent entities
     */
    List<DeadLetterEvent> findAll();

    /**
     * Finds a dead letter event by its ID.
     * @param id the ID of the dead letter event
     * @return an Optional containing the DeadLetterEvent if found, or empty if not found
     */
    Optional<DeadLetterEvent> findById(Integer id);

    void deleteById(Integer id);
}