package de.fhms.sweng.contactlist.inbound.ExpetionHandler;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.jpa.JpaObjectRetrievalFailureException;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.fasterxml.jackson.core.JsonProcessingException;

import de.fhms.sweng.contactlist.model.Exception.*;

import org.slf4j.Logger;

import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.QueryTimeoutException;

import java.time.LocalDateTime;


/**
 * GlobalExceptionHandler is a centralized exception handler for the application.
 * It handles specific exceptions and provides appropriate HTTP responses with error details.
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    
   private final Logger LOGGER = LoggerFactory.getLogger(getClass());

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
            HttpStatus.NOT_FOUND.value(), //404 Error 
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
    @ExceptionHandler(AlreadyExisits.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyExists(AlreadyExisits ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.CONFLICT.value(),  // 409 Conflict
            ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    //TODO FIX THESE EXP TO THE RIGHT STATUS
    //FOR REFLECTOION ERRORS FOR UPDATING FOR THE GENERIC METHOD updateAttributeById in userService
    @ExceptionHandler(IllegalAccessException.class)
    public ResponseEntity<String> handleIllegalAccessException(IllegalAccessException ex) {
    return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Auf ein Feld oder eine Methode konnte nicht zugegriffen werden: " + ex.getMessage());
    }

    //FOR REFLECTOION ERRORS FOR UPDATING FOR THE GENERIC METHOD updateAttributeById in userService
    @ExceptionHandler(NoSuchFieldException.class)
    public ResponseEntity<String> handleNoSuchFieldException(NoSuchFieldException ex) {
    return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body("Das angegebene Feld existiert nicht: " + ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity
        .status(HttpStatus.BAD_REQUEST)
        .body("The givin inpute was invalid: " + ex.getMessage());
    }


    //FOR DB ERORRS
    @ExceptionHandler({
    DataIntegrityViolationException.class,
    DataAccessResourceFailureException.class,
    QueryTimeoutException.class,
    JpaObjectRetrievalFailureException.class,
    TransactionSystemException.class,
    OptimisticLockException.class
})
public ResponseEntity<String> handleRepositoryExceptions(RuntimeException ex) {
    LOGGER.error("Repository layer error: ", ex);
    return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Ein interner Datenbankfehler ist aufgetreten.");
}

    /**
     * Handles Feign Client Errors that could not be fixed with a standart response
     * @param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(ExternalApiRuntimeException.class)
    public ResponseEntity<ErrorResponse> OutboxDeliveryException(ExternalApiRuntimeException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.SERVICE_UNAVAILABLE.value(), 
            ex.toString()
        );
        return new ResponseEntity<>(error, HttpStatus.SERVICE_UNAVAILABLE);
    }

    /**
     * Handles RabittMQ retry Errors that tryed to send a Evenet mulipte times, but the event could not be sended to RabbitMQ 
     *@param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(JsonProcessingException.class)
    public ResponseEntity<ErrorResponse> handleJsonProcessingException(JsonProcessingException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(), 
            ex.toString()
        );
        return new ResponseEntity<>(error, HttpStatus.SERVICE_UNAVAILABLE);
    }


     /**
     * Handles RabittMQ retry Errors that tryed to send a Evenet mulipte times, but the event could not be sended to RabbitMQ 
     *@param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(ExternalApiRuntimeException.class)
    public ResponseEntity<ErrorResponse> handleExternalApiException(ExternalApiRuntimeException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.SERVICE_UNAVAILABLE.value(), 
            ex.toString()
        );
        return new ResponseEntity<>(error, HttpStatus.SERVICE_UNAVAILABLE);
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
            ex.toString()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

   

  

}

