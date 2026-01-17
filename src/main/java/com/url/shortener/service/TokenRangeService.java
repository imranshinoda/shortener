package com.url.shortener.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import com.url.shortener.entity.TokenRange;
import com.url.shortener.repository.TokenRangeRepository;

@Service
public class TokenRangeService {

    private static final long RANGE_SIZE = 1000;

    private final TokenRangeRepository repo;
    private TokenRange current;

    public TokenRangeService(TokenRangeRepository repo) {
        this.repo = repo;
        this.current = repo.findById(1L).orElseGet(this::initRange);
    }

    private TokenRange initRange() {
        TokenRange tr = new TokenRange();
        tr.setId(1L);
        tr.setRangeStart(0);
        tr.setRangeEnd(RANGE_SIZE - 1);
        tr.setCurrentValue(0);
        return repo.save(tr);
    }

    @Transactional
    public synchronized long nextId() {
        if (current.getCurrentValue() > current.getRangeEnd()) {
            long nextStart = current.getRangeEnd() + 1;
            current.setRangeStart(nextStart);
            current.setRangeEnd(nextStart + RANGE_SIZE - 1);
            current.setCurrentValue(nextStart);
        }
        long id = current.getCurrentValue();
        current.setCurrentValue(id + 1);
        repo.save(current);
        return id;
    }
}
