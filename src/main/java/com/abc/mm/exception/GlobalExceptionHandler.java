package com.abc.mm.exception;

import com.abc.mm.payload.ErrorDetails;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

        // handle 401
        @ExceptionHandler(UnauthorizedException.class)
        public ResponseEntity<ErrorDetails> handleUnauthorizedException(
                UnauthorizedException exception,
                WebRequest request) {
            ErrorDetails errorDetails = new ErrorDetails(
                    new Date(),
                    exception.getMessage(),
                    request.getDescription(false)
            );
            return new ResponseEntity<>(errorDetails, HttpStatus.UNAUTHORIZED);
        }

        // handle 404
        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException exception, WebRequest request){
            ErrorDetails errorDetails = new ErrorDetails(new Date(),exception.getMessage(),request.getDescription(false));
            return  new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
        }

        // 409 - Conflict (resource already exists)
        @ExceptionHandler(ResourceAlreadyExistException.class)
        public ResponseEntity<ErrorDetails> handleResourceAlreadyExistException(
                ResourceAlreadyExistException exception,
                WebRequest request) {
            ErrorDetails errorDetails = new ErrorDetails(
                    new Date(),
                    exception.getMessage(),
                    request.getDescription(false)
            );
            return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);
        }
        @ExceptionHandler(AppException.class)
        public ResponseEntity<ErrorDetails> handleBlogAPIException(AppException exception,WebRequest request){
            ErrorDetails errorDetails = new ErrorDetails(new Date(),exception.getMessage(),request.getDescription(false));
            return  new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
        }
        @ExceptionHandler(Exception.class)
        public  ResponseEntity<ErrorDetails> handleGlobalException(Exception exception,WebRequest request){
            ErrorDetails details = new ErrorDetails(new Date(),exception.getMessage(), request.getDescription(false));
            return new ResponseEntity<>(details,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        @Override
        protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

            Map<String,String> errors = new HashMap<>();
            ex.getBindingResult().getAllErrors().forEach((error)->{
                String field = ((FieldError)error).getField();
                String message = error.getDefaultMessage();
                errors.put(field,message);
            });
            return  new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
        }

    }
