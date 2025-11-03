package com.devtiro.tickets.controllers;

import com.devtiro.tickets.domain.dtos.ErrorDto;
import com.devtiro.tickets.domain.exceptions.*;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice //pour appliquer une logique globale (intercepteurs, gestion d’erreurs, binding…) à tous les contrôleurs.
@Slf4j  // easy access to the logger
public class GlobalExceptionHandler {

    @ExceptionHandler(TicketNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTicketNotFoundException(TicketNotFoundException exception) {
        log.error("Caught TicketNotFoundException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("Ticket Not Found");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(TicketsSoldOutException.class)
    public ResponseEntity<ErrorDto> handleTicketsSoldOutExceptionException(TicketsSoldOutException exception) {
        log.error("Caught TicketsSoldOutException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("Tickets are Sold Out for this ticket type");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(QrCodeNotFoundException.class)
    public ResponseEntity<ErrorDto> handleQrCodeNotFoundException(QrCodeNotFoundException exception) {
        log.error("Caught QrCodeNotFoundException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("QR Code Not Found");
        return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(QrCodeGenerationException.class)
    public ResponseEntity<ErrorDto> handleUserNotFoundException(QrCodeGenerationException exception) {
        log.error("Caught QrcCodeGenerationException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("Unable to generate QR Code");
        return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> handleUserNotFoundException(UserNotFoundException exception) {
        log.error("Caught UserNotFoundException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("User not found");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EventUpdateException.class)
    public ResponseEntity<ErrorDto> handleEventUpdateException(EventUpdateException exception) {
        log.error("Caught EventUpdateException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("Event update failed");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(TicketTypeNotFoundException.class)
    public ResponseEntity<ErrorDto> handleTicketTypeNotFoundException(TicketTypeNotFoundException exception) {
        log.error("Caught TicketTypeNotFoundException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("TicketType not found");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ErrorDto> handleEventNotFoundException(EventNotFoundException exception) {
        log.error("Caught EventNotFoundException", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("Event not found");
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> handleMethodeArgumentNotValidException(MethodArgumentNotValidException exception) {
        log.error("Caught handleMethodeArgumentNotValidException", exception);
        ErrorDto errorDto = new ErrorDto();
        // binding a utiliser si on a @RequestBody
        BindingResult bindingResult = exception.getBindingResult(); // BindingResult n’est pas vraiment un tableau, mais un objet qui contient toutes les erreurs de validation générées par @Valid.
        List<FieldError> fieldErrors = bindingResult.getFieldErrors();
        String errorMessage = fieldErrors.stream().findFirst().map(
                fieldError -> fieldError.getField() + ": "+ fieldError.getDefaultMessage()
        ).orElse("An unknown error occurred");
        errorDto.setError(errorMessage);
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorDto> handleConstraintViolation(ConstraintViolationException exception) {
        log.error("Caught ConstraintViolationException", exception);
        ErrorDto errorDto = new ErrorDto();

        String errorMessage = exception.getConstraintViolations().stream().findFirst().map(
                violation -> violation.getPropertyPath() + ": " + violation.getMessage()
        ).orElse("Constraint violation occurred");

        errorDto.setError(errorMessage);
        return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> handleException(Exception exception) {
        log.error("Caught exception", exception);
        ErrorDto errorDto = new ErrorDto();
        errorDto.setError("An unknown error occurred");
        return new ResponseEntity<>(errorDto, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
