package de.fhms.sweng.contactlist.inbound.ExpetionHandler;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.orm.jpa.JpaObjectRetrievalFailureException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.fasterxml.jackson.core.JsonProcessingException;

import de.fhms.sweng.contactlist.model.Exception.AlreadyExisitsException;
import de.fhms.sweng.contactlist.model.Exception.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.model.Exception.ExternalApiRuntimeException;
import de.fhms.sweng.contactlist.model.Exception.FriendListNotFound;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.Exception.NotUpdatedExpetion;
import io.jsonwebtoken.io.IOException;
import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.QueryTimeoutException;

//IOException, NoSuchAlgorithmException, InvalidKeySpecException, java.io.IOException
/**
 * GlobalExceptionHandler is a centralized exception handler for the application.
 * It handles specific exceptions and provides appropriate HTTP responses with error details.
 */
/**
 * GlobalExceptionHandler is a centralized exception handling component for the application.
 * <p>
 * This class uses Spring's {@link org.springframework.web.bind.annotation.ControllerAdvice}
 * to intercept and handle exceptions thrown by controller methods across the application.
 * It provides specific handlers for various custom and standard exceptions, mapping them
 * to appropriate HTTP status codes and response bodies.
 * </p>
 *
 * <p>
 * The handled exceptions include:
 * <ul>
 *   <li>IO and cryptographic exceptions related to JWT signing keys</li>
 *   <li>Resource not found and conflict exceptions (e.g., NotFoundException, AlreadyInFriendListException)</li>
 *   <li>Reflection-related exceptions for dynamic attribute updates</li>
 *   <li>Database and repository layer exceptions</li>
 *   <li>Authentication and external API errors</li>
 *   <li>Input validation and type mismatch errors</li>
 *   <li>Generic runtime and unhandled exceptions</li>
 * </ul>
 * </p>
 *
 * <p>
 * Each handler method logs the exception (where appropriate) and returns a
 * {@link org.springframework.http.ResponseEntity} containing an error response object or message,
 * along with the corresponding HTTP status code.
 * </p>
 *
 * <p>
 * This approach ensures consistent error handling and response formatting throughout the application.
 * </p>
 *
 * @see org.springframework.web.bind.annotation.ControllerAdvice
 * @see org.springframework.web.bind.annotation.ExceptionHandler
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    
   private final Logger LOGGER = LoggerFactory.getLogger(getClass());

   //TODO validate the methods 
    //TODO validate the methods 
     //TODO validate the methods 

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
         ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(), 
            HttpStatus.BAD_REQUEST.value(),
            "Validation failed:" + ex.getMessage());
    
       return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }


     /**
     * Handles IOException, NoSuchAlgorithmException, InvalidKeySpecException, java.io.IOException which can caused by the loding the SigningKeys for JWT
     * retuern a 500 HTTP Status response
     * @param e The RuntimeExpcetion instance. 
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler({
        IOException.class,
        NoSuchAlgorithmException.class,
        InvalidKeySpecException.class,
        java.io.IOException.class
    })
    public ResponseEntity<ErrorResponse> handleLodingSiginKeysExp(RuntimeException e) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(), 
            HttpStatus.INTERNAL_SERVER_ERROR.value(), 
            e.getMessage());

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }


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
    @ExceptionHandler(AlreadyExisitsException.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyExists(AlreadyExisitsException ex) {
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
            .body("Intern DB Erorr");
}

    /**
     * Handels a AuthenticationException that can be caused if the login fail
     *@param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> AuthenticationException(AuthenticationException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(), 
            ex.toString()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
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

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<String> handleNumberFormatException(NumberFormatException ex) {
        return ResponseEntity.badRequest().body("Invalid format for path variable: " + ex.getMessage());
    }
    
    // Optional: allgemeiner Fehler-Handler
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.badRequest().body("Invalid input: " + ex.getMessage());
    }

    /**
     * To handle all other RuntimeExceptions as a 500 Intital Server Erorr
     *@param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> RuntimeException(RuntimeException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(), 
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

