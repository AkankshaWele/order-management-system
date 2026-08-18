// package order_management_system.exception;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.MethodArgumentNotValidException;
// import org.springframework.web.bind.annotation.ExceptionHandler;
// import org.springframework.web.bind.annotation.RestControllerAdvice;

// import java.util.Map;

// @RestControllerAdvice
// public class GlobalExceptionHandler {

//     @ExceptionHandler(DuplicateEmailException.class)
//     public ResponseEntity<Map<String, String>> handleDuplicateEmail(
//             DuplicateEmailException exception) {

//         return ResponseEntity
//                 .status(HttpStatus.CONFLICT)
//                 .body(Map.of("error", exception.getMessage()));
//     }

//     @ExceptionHandler(DuplicateOrderException.class)
//     public ResponseEntity<Map<String, String>> handleDuplicateOrder(
//             DuplicateOrderException exception) {

//         return ResponseEntity
//                 .status(HttpStatus.CONFLICT)
//                 .body(Map.of("error", exception.getMessage()));
//     }

//     @ExceptionHandler(UserNotFoundException.class)
//     public ResponseEntity<Map<String, String>> handleUserNotFound(
//             UserNotFoundException exception) {

//         return ResponseEntity
//                 .status(HttpStatus.NOT_FOUND)
//                 .body(Map.of("error", exception.getMessage()));
//     }

//     @ExceptionHandler(MethodArgumentNotValidException.class)
//     public ResponseEntity<Map<String, String>> handleValidationErrors(
//             MethodArgumentNotValidException exception) {

//         String message = exception.getBindingResult()
//                 .getFieldErrors()
//                 .stream()
//                 .findFirst()
//                 .map(error -> error.getDefaultMessage())
//                 .orElse("Validation failed");

//         return ResponseEntity
//                 .status(HttpStatus.BAD_REQUEST)
//                 .body(Map.of("error", message));
//     }

//     @ExceptionHandler(Exception.class)
//     public ResponseEntity<Map<String, String>> handleException(
//             Exception exception) {

//         return ResponseEntity
//                 .status(HttpStatus.BAD_REQUEST)
//                 .body(Map.of("error", exception.getMessage()));
//     }
// }

package order_management_system.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateEmail(
            DuplicateEmailException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(DuplicateOrderException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateOrder(
            DuplicateOrderException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleUserNotFound(
            UserNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleOrderNotFound(
            OrderNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("Validation failed");

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", message));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleInvalidJson(
            HttpMessageNotReadableException exception) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Invalid JSON request"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleUnexpectedException(
            Exception exception) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Internal server error"));
    }
}