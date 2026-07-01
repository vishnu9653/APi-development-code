package psa.in.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import psa.in.dto.ErrorDto;
import psa.in.exception.RecordNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorDto> RuntimeExceptionHandler(
            RuntimeException e,
            WebRequest request
    ) {
        ErrorDto error = new ErrorDto();
        error.setMessage(e.getMessage());
        error.setUrl(request.getDescription(true));
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RecordNotFoundException.class)
    public ResponseEntity<ErrorDto> RecordNotFoundExceptionHandler(
            RuntimeException e,
            WebRequest request
    ) {
        ErrorDto error = new ErrorDto();
        error.setMessage(e.getMessage());
        error.setUrl(request.getDescription(true));
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}