package com.ayda.bankify.exception;

import com.ayda.bankify.dto.error.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {


    // 404 - Customer not found
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ApiError> handleCustomerNotFound(
            CustomerNotFoundException ex,
            HttpServletRequest request)

    {
    log.error("customer not found...");
    ApiError apiError = new ApiError(HttpStatus.NOT_FOUND.value(),
            "customer not found",
            ex.getMessage(),
            request.getRequestURI());
    return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);

    }


    // 404 - Account not found
    public ResponseEntity<ApiError> handleAccountNotFound
            (AccountNotFoundException ex,
             HttpServletRequest request)
    {
        log.error("Account Not Found");

        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND.value(),
               "Account Not Found",
                ex.getMessage(),
                request.getRequestURI());

        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);

    }

    // 400 - Balance problem
    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ApiError> handleBalanceError(
            InsufficientBalanceException ex,
            HttpServletRequest request) {

        log.error("Balance insufficient: {}", ex.getMessage());

        ApiError error = new ApiError(
                HttpStatus.BAD_REQUEST.value(),
                "Insufficient Balance",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }


    // generic fallback (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneral(
            Exception ex,
            HttpServletRequest request) {

        log.error("Unexpected error", ex);

        ApiError error = new ApiError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationErrors(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        List<String> errors = ex.getBindingResult() // جمع کردنِ تمام validation errorها و تبدیلشان به یک لیست از پیام‌های قابل‌خواندن برای API.
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .toList();

        ApiError error = new ApiError(
                HttpStatus.BAD_REQUEST.value(),
                "Validation Error",
                errors.toString(),
                request.getRequestURI()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
