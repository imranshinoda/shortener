package com.url.shortener.controller;

import org.springframework.web.bind.annotation.*;

import com.url.shortener.entity.DomainMetric;
import com.url.shortener.service.DomainMetricService;
import com.url.shortener.service.RedirectService;
import com.url.shortener.service.UrlShortenerService;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrlShortenerController {

    private final UrlShortenerService service;
    private final RedirectService redirectService;
    private final DomainMetricService dService;

    public UrlShortenerController(UrlShortenerService service,
    		RedirectService redirectService,
    		DomainMetricService dService) {
        this.service = service;
        this.redirectService = redirectService;
        this.dService = dService;
    }

    @PostMapping("/shorten")
    public Map<String, String> shorten(@RequestParam String url) {
        return Map.of("shortUrl", service.shorten(url));
    }
    
    @GetMapping("/{code}")
    public void redirect(@PathVariable String code,
                          HttpServletResponse response) throws IOException {

    	String longUrl = redirectService.getLongUrl(code);
        response.setStatus(HttpServletResponse.SC_MOVED_PERMANENTLY);
        response.setHeader("Location", longUrl);
    }
    
    @GetMapping("/top-domains")
    public Map<String, Long> topDomains() {

        List<DomainMetric> top = dService.top3Domains();
        Map<String, Long> response = new LinkedHashMap<>();
        for (DomainMetric dm : top) {
            response.put(dm.getDomain(), dm.getCount());
        }
        return response;
    }
}
