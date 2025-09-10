package com.israelnavarreterodriguez.kafkaproject.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.http.HttpStatus;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString
public class FunctionalException extends Exception{

    public FunctionalException(String message, HttpStatus httpStatus) {
        this.message = message;
        this.httpStatus = httpStatus;
    }

    private String message;
    private HttpStatus httpStatus;
}
