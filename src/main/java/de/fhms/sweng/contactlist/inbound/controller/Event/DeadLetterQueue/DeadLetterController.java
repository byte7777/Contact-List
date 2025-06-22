package de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
@RestController
@RequestMapping("/rest/dead-events")
@RequiredArgsConstructor
public class DeadLetterController {

    @Autowired
    private DeadLetterService deadLetterService;


    //TODO ADD POSTMAN TEST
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

    //TODO ADD POSTMAN TEST
    /**
     * Resends a dead letter event by its UUID.
     *
     * @param id The UUID of the dead letter event to resend.
     * @return Success message.
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("resend/{id}")
    public String resend(@PathVariable int id) {
        deadLetterService.resendEvent(id);
        return "Resend was successfully";
    }

    //TODO ADD POSTMAN TEST
    /**
     * Deletes a dead letter event by its UUID.
     *
     * @param id The UUID of the dead letter event to delete.
     * @return Success message.
     */
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        deadLetterService.deleteEvent(id);
        return "Dead Letter was delete";
    }
}
