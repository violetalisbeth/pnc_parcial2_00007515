package com.ncpas.parcial2.domain.dto;

public class MagicProvideRequest {
    private String title;
    private String content;

    public MagicProvideRequest() {
    }

    public MagicProvideRequest(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
