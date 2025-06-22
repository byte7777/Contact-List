package de.fhms.sweng.contactlist.inbound.ExpetionHandler;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
 * It uses Spring's {@link org.springframework.web.bind.annotation.ControllerAdvice} to intercept and handle
 * exceptions thrown by controllers, providing consistent error responses and HTTP status codes.
 * </p>
 * <p>
 * The handler covers a wide range of exception scenarios, including:
 * <ul>
 *     <li>Validation errors (e.g., {@link org.springframework.web.bind.MethodArgumentNotValidException})</li>
 *     <li>Resource not found (e.g., NotFoundException, FriendListNotFound)</li>
 *     <li>Conflict situations (e.g., AlreadyInFriendListException, AlreadyExisitsException)</li>
 *     <li>Database and repository errors (e.g., {@link org.springframework.dao.DataIntegrityViolationException})</li>
 *     <li>Authentication and authorization errors (e.g., {@link org.springframework.security.core.AuthenticationException})</li>
 *     <li>Reflection and runtime errors (e.g., {@link java.lang.IllegalAccessException}, {@link java.lang.NoSuchFieldException})</li>
 *     <li>External API and messaging errors (e.g., JsonProcessingException, ExternalApiRuntimeException)</li>
 *     <li>Generic and uncaught exceptions</li>
 * </ul>
 * </p>
 * <p>
 * Each handler method returns a {@link org.springframework.http.ResponseEntity} containing an {@code ErrorResponse}
 * object or a descriptive error message, along with the appropriate HTTP status code.
 * </p>
 * <p>
 * This approach ensures that clients receive meaningful and standardized error information, improving
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    
   private final Logger LOGGER = LoggerFactory.getLogger(getClass());

     /**
     * Handles MethodArgumentNotValidException
     * retuern a 500 HTTP Status response
     * @param e The MethodArgumentNotValidException instance. 
     * @return A ResponseEntity containing the error details with a 400 Bad Request HTTP STATUS
     */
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

     /**
     * Handles IllegalArgumentException if the user inputes a wrong input format 
     * Returns a 500 Internal Server Error response with a descriptive message.
     *
     * @param ex the IllegalArgumentException instance
     * @return a ResponseEntity with error message and HTTP status
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException (IllegalArgumentException  ex) {
           ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(),  // 400 Conflict
            ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

      /**
     * Handles IllegalAccessException thrown during reflection-based attribute updates.
     * Returns a 500 Internal Server Error response with a descriptive message.
     *
     * @param ex the IllegalAccessException instance
     * @return a ResponseEntity with error message and HTTP status
     */
    @ExceptionHandler(IllegalAccessException.class)
    public ResponseEntity<String> handleIllegalAccessException(IllegalAccessException ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Could not access a field or method: " + ex.getMessage());
    }

 
    /**
     * Handles NoSuchFieldException thrown during reflection-based attribute updates.
     * Returns a 400 Bad Request response with a descriptive message.
     *
     * @param ex the NoSuchFieldException instance
     * @return a ResponseEntity with error message and HTTP status
     */
    @ExceptionHandler(NoSuchFieldException.class)
    public ResponseEntity<String> handleNoSuchFieldException(NoSuchFieldException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("The specified field does not exist: " + ex.getMessage());
    }


     /**
     * Handles Repository Exceptions thrown during the repositorys
     * Returns a 400 Bad Request response with a descriptive message.
     *
     * @param ex the RuntimeException instance
     * @return a ResponseEntity with error message and HTTP status
     */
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

    /**
     * Handles NumberFormatException.
     * @param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<ErrorResponse> handleNumberFormatException(NumberFormatException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(),
            "Invalid format for path variable: " + ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles MethodArgumentTypeMismatchException.
     * @param ex The Exception instance.
     * @return A ResponseEntity containing the error details and HTTP status.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(),
            "Invalid input: " + ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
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

