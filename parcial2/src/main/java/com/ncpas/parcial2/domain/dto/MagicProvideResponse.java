package com.ncpas.parcial2.domain.dto;

public class MagicProvideResponse {
    private String message;

    public MagicProvideResponse() {
    }

    public MagicProvideResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
