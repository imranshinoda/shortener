package com.url.shortener.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.url.shortener.entity.DomainMetric;
import com.url.shortener.repository.DomainMetricRepository;

import java.net.URI;
import java.util.List;

@Service
public class DomainMetricService {

    private final DomainMetricRepository repo;

    public DomainMetricService(DomainMetricRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public void recordDomain(String longUrl) {

        String domain = extractDomain(longUrl);

        DomainMetric metric = repo.findById(domain)
                .orElseGet(() -> {
                    DomainMetric dm = new DomainMetric();
                    dm.setDomain(domain);
                    dm.setCount(0);
                    return dm;
                });

        metric.setCount(metric.getCount() + 1);
        repo.save(metric);
    }

    public List<DomainMetric> top3Domains() {
        return repo.findTop3ByOrderByCountDesc();
    }

    private String extractDomain(String url) {
        try {
            return URI.create(url).getHost().replaceFirst("^www\\.", "");
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid URL");
        }
    }
}
