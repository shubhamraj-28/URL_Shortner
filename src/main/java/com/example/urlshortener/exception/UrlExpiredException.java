package com.example.urlshortener.exception;

public class UrlExpiredException extends RuntimeException {

    public UrlExpiredException(String shortUrl) {
        super("The short URL has expired: " + shortUrl);
    }
}
