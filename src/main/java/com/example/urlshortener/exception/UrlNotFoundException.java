package com.example.urlshortener.exception;

public class UrlNotFoundException extends RuntimeException {

    public UrlNotFoundException(String shortUrl) {
        super("No URL found for short code: " + shortUrl);
    }
}
