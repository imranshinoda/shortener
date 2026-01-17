package com.url.shortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.url.shortener.entity.UrlMapping;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {
    Optional<UrlMapping> findByLongUrl(String longUrl);
    Optional<UrlMapping> findByShortCode(String shortCode);
}

