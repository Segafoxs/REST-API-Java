package ru.iFellow.dto;

import java.time.LocalDateTime;
import java.util.List;

public class Error {

    private String code;
    private String message;
    private LocalDateTime timestamp;


    public Error(String code, String message, LocalDateTime timestamp) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
    }

}
