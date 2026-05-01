package com.example.urlshortener.exception;

public class InvalidUrlException extends RuntimeException {

    public InvalidUrlException(String url) {
        super("The provided URL is invalid: " + url);
    }
}
