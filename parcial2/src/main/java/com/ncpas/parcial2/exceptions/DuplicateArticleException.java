package com.ncpas.parcial2.exceptions;

public class DuplicateArticleException {
    private String message;

    public DuplicateArticleException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
