package ru.tgtmarket.demo.utils;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import ru.tgtmarket.demo.dto.ErrorResponseDto;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    // @ExceptionHandler(IllegalAccessError.class)
    // public ResponseEntity<ErrorResponseDto> IllegalAccessErrorhandler(Exception e) {
    //     return ResponseEntity
    //         .status(401)
    //         .body(new ErrorResponseDto(
    //             e.getMessage(),
    //             LocalDateTime.now()
    //         )
    //     );
    // }

    @ExceptionHandler(IllegalAccessError.class)
    public ResponseEntity<ErrorResponseDto> IllegalAccessErrorHandle(Exception e) {
        return ResponseEntity
            .status(HttpStatus.FORBIDDEN)
            .body(new ErrorResponseDto(
                e.getMessage(),
                LocalDateTime.now()
            )
        );
    }

    // @ExceptionHandler(ConnectException.class)
    // public ResponseEntity<ErrorResponseDto> ConnectExceptionHandler(Exception e) {
        
    //     log.info(redisHost);
    //     log.info(redisPort);
        
    //     return ResponseEntity
    //         .status(HttpStatus.INTERNAL_SERVER_ERROR)
    //         .body(
    //             new ErrorResponseDto(
    //                 e.getMessage(),
    //                 LocalDateTime.now()
    //             )
    //         );
    // }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> MethodArgumentNotValidExceptionHandler(Exception e) {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(new ErrorResponseDto(
                e.getMessage(),
                LocalDateTime.now()
            )
        );
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> EntityNotFoundExceptionHandler(Exception e) {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponseDto(
                e.getMessage(),
                LocalDateTime.now()
            )
        );
    }
}
