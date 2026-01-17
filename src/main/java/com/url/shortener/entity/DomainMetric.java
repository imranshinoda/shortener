package com.url.shortener.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "domain_metrics")
public class DomainMetric {

    @Id
    private String domain;

    private long count;

    public String getDomain() { return domain; }
    public long getCount() { return count; }

    public void setDomain(String domain) { this.domain = domain; }
    public void setCount(long count) { this.count = count; }
}

