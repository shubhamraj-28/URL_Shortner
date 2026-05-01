package com.example.urlshortener.service;

import com.example.urlshortener.repository.UrlMappingRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
public class ExpiredUrlCleanupTask {
    
    private final UrlMappingRepository repository;
    
    public ExpiredUrlCleanupTask(UrlMappingRepository repository) {
        this.repository = repository;
    }
    
    @Scheduled(fixedRate = 60000) // Run every minute
    @Transactional
    public void cleanup() {
        repository.deleteByExpirationDateBefore(LocalDateTime.now());
    }
}
