package com.url.shortener.service;

import org.springframework.stereotype.Service;

import com.url.shortener.repository.UrlMappingRepository;

@Service
public class RedirectService {

    private final UrlMappingRepository repo;

    public RedirectService(UrlMappingRepository repo) {
        this.repo = repo;
    }

    public String getLongUrl(String shortCode) {
        return repo.findByShortCode(shortCode)
                .map(mapping -> mapping.getLongUrl())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid or expired short URL"));
    }
}

