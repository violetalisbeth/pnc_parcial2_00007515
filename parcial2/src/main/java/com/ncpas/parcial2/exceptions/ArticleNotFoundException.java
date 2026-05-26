package com.ncpas.parcial2.exceptions;

public class ArticleNotFoundException {
    private String message;

    public ArticleNotFoundException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
