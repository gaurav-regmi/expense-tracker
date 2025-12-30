package com.expense.tracker.exception;

import com.expense.tracker.builder.ResponseBuilder;
import com.expense.tracker.builder.ResponseMsg;
import com.expense.tracker.constant.MsgConstant;
import com.expense.tracker.dto.GenericResponse;
import com.expense.tracker.dto.ServerResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneralException(Exception ex) {
        ServerResponse serverResponse = ResponseMsg.failed(MsgConstant.INTERNAL_SERVER_ERROR);
        return new ResponseEntity<>(ResponseBuilder.buildResponse(serverResponse), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(InvalidDataException.class)
    public ResponseEntity<?> handleGeneralException(InvalidDataException ex) {
        GenericResponse response = ResponseBuilder.buildFailedResponse(ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleAuthenticationException(BadCredentialsException ex) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(ResponseBuilder.buildFailedResponse(MsgConstant.User.INVALID_CREDENTIALS));
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<?> handleAuthenticationException(UnauthorizedException ex) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(ResponseBuilder.buildFailedResponse("Authentication failed: " + ex.getMessage()));
    }
}
