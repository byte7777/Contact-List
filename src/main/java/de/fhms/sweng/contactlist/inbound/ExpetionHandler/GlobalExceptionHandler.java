package de.fhms.sweng.contactlist.inbound.ExpetionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import de.fhms.sweng.contactlist.model.ExceptionModel.*;

import java.time.LocalDateTime;

/**
 * GlobalExceptionHandler is a centralized exception handler for the application.
 * It handles specific exceptions and provides appropriate HTTP responses with error details.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles NotFoundException and returns a 404 Not Found response.
     *
     * @param e The NotFoundException instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(NotFoundException e) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(),
            e.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     * Handles AlreadyInFriendListException and returns a 409 Conflict response.
     *
     * @param ex The AlreadyInFriendListException instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(AlreadyInFriendListException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyInFriendList(AlreadyInFriendListException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.CONFLICT.value(),  // 409 Conflict
            ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    /**
     * Handles FriendListNotFound and returns a 404 Not Found response.
     *
     * @param ex The FriendListNotFound instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(FriendListNotFound.class)
    public ResponseEntity<ErrorResponse> handleFriendListNotFound(FriendListNotFound ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(),  // 404 Not Found
            ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     * Handles NotUpdatedExpetion and returns a 500 Internal Server Error response.
     *
     * @param ex The NotUpdatedExpetion instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(NotUpdatedExpetion.class)
    public ResponseEntity<ErrorResponse> handleNotUpdated(NotUpdatedExpetion ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(),  // 500 Server Error oder maybe 400 Bad Request
            ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Handles UserAlreadyExisits and returns a 409 Conflict response.
     *
     * @param ex The UserAlreadyExisits instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(UserAlreadyExisits.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyExists(UserAlreadyExisits ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.CONFLICT.value(),  // 409 Conflict
            ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    /**
     * Handles all other exceptions and returns a 500 Internal Server Error response.
     *
     * @param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAll(Exception ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "Ein unerwarteter Fehler ist aufgetreten."
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

