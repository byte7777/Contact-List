package de.fhms.sweng.contactlist.outbound.Event.Outbox;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;

import java.util.List;
import java.util.UUID;

/**
 * Repository interface for accessing {@link OutboxEvent} entities in the database.
 * Provides methods to find pending outbox events and mark events as published.
 */
@Repository
public interface OutboxRepository extends JpaRepository<OutboxEvent, UUID> {

    /**
     * Finds all outbox events that have not been published and have a retry count less than 5.
     * @return a list of pending OutboxEvent entities
     */
    @Query("SELECT e FROM OutboxEvent e WHERE e.published = false AND e.retryCount < 5")
    List<OutboxEvent> findPendingEvents();

    /**
     * Marks the outbox event with the given ID as published.
     * @param id the UUID of the outbox event to mark as published
     */
    @Modifying
    @Query("UPDATE OutboxEvent e SET e.published = true WHERE e.id = :id")
    void markAsPublished(@Param("id") int id);

    void deleteById(int id);

    Object findById(int anyInt);
}