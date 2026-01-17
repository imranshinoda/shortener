package com.url.shortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.url.shortener.entity.TokenRange;

public interface TokenRangeRepository extends JpaRepository<TokenRange, Long> {
}

