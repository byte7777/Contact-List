package de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterService;
import de.fhms.sweng.contactlist.outbound.Event.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/dead-events")
@RequiredArgsConstructor
/**
 * The Dead Letter Queue Controller for the Admin of the aplication 
 */
//TODO ADD THESE API TO AN ADMIN CONTROLLER 
public class DeadLetterController {

    private DeadLetterService deadLetterService;

    @GetMapping
    public List<DeadLetterEventDTO> listDeadEvents() {
        return deadLetterService.getUnresolvedEvents();
        
    }

    @PostMapping("/{id}/resend")
    public String resend(@PathVariable UUID id) {
        deadLetterService.resendEvent(id);
        return "Resend was successfully";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable UUID id) {
        deadLetterService.deleteEvent(id);
        return "Dead Letter was delete";
    }
}
