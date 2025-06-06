package de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterService;
import de.fhms.sweng.contactlist.outbound.Event.RequiredArgsConstructor;

/**
 * Controller for managing the Dead Letter Queue (DLQ) events.
 * Provides endpoints for listing, resending, and deleting dead letter events.
 * Intended for administrative use.
 */
//TODO ADD THESE API TO AN ADMIN CONTROLLER 
@RestController
@RequestMapping("/rest/dead-events")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ADMIN')" ) //only admin should be able to use this 
public class DeadLetterController {

    @Autowired
    private DeadLetterService deadLetterService;

    /**
     * Lists all unresolved dead letter events.
     *
     * @return List of unresolved DeadLetterEventDTOs.
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/get")
    public List<DeadLetterEventDTO> listDeadEvents() {
        return deadLetterService.getUnresolvedEvents();
    }

    /**
     * Resends a dead letter event by its UUID.
     *
     * @param id The UUID of the dead letter event to resend.
     * @return Success message.
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/{id}/resend")
    public String resend(@PathVariable UUID id) {
        deadLetterService.resendEvent(id);
        return "Resend was successfully";
    }

    /**
     * Deletes a dead letter event by its UUID.
     *
     * @param id The UUID of the dead letter event to delete.
     * @return Success message.
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable UUID id) {
        deadLetterService.deleteEvent(id);
        return "Dead Letter was delete";
    }
}
