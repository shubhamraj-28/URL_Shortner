package com.example.urlshortener.dto;

public class ShortenRequest {
    private String longUrl;
    private Long timeout;

    public String getLongUrl() { return longUrl; }
    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }

    public Long getTimeout() { return timeout; }
    public void setTimeout(Long timeout) { this.timeout = timeout; }
}
