package com.url.shortener.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "url_mapping")
public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "long_url", nullable = false, unique = true, length = 2048)
    private String longUrl;

    @Column(name = "short_code", nullable = false, unique = true)
    private String shortCode;

    public Long getId() { return id; }
    public String getLongUrl() { return longUrl; }
    public String getShortCode() { return shortCode; }

    public void setId(Long id) { this.id = id; }
    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
}

