package com.example.demo.exceptions;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class CustomException extends RuntimeException {
  public CustomException(String mensaje) {
        super(mensaje); // Mensaje de error personalizado
    }
}
