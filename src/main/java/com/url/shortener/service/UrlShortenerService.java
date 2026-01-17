package com.url.shortener.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.url.shortener.entity.UrlMapping;
import com.url.shortener.repository.UrlMappingRepository;

@Service
public class UrlShortenerService {

    private static final String DOMAIN = "iab.ly/";

    private final UrlMappingRepository repo;
    private final TokenRangeService tokenService;
    private final Base62Encoder encoder;
    private final DomainMetricService metricService;

    public UrlShortenerService(
            UrlMappingRepository repo,
            TokenRangeService tokenService,
            Base62Encoder encoder,
            DomainMetricService metricService) {
        this.repo = repo;
        this.tokenService = tokenService;
        this.encoder = encoder;
        this.metricService = metricService;
    }

    @Cacheable(value = "urlCache", key = "#longUrl")
    public String shorten(String longUrl) {
        return repo.findByLongUrl(longUrl)
                .map(m -> DOMAIN + m.getShortCode())
                .orElseGet(() -> create(longUrl));
    }

    private String create(String longUrl) {
        long id = tokenService.nextId();
        String code = encoder.encode(id);

        UrlMapping mapping = new UrlMapping();
        mapping.setLongUrl(longUrl);
        mapping.setShortCode(code);
        repo.save(mapping);
        
        metricService.recordDomain(longUrl);

        return DOMAIN + code;
    }
}

