package com.url.shortener.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "token_range")
public class TokenRange {

    @Id
    private Long id;

    private long rangeStart;
    private long rangeEnd;
    private long currentValue;

    public Long getId() { return id; }
    public long getRangeStart() { return rangeStart; }
    public long getRangeEnd() { return rangeEnd; }
    public long getCurrentValue() { return currentValue; }

    public void setId(Long id) { this.id = id; }
    public void setRangeStart(long rangeStart) { this.rangeStart = rangeStart; }
    public void setRangeEnd(long rangeEnd) { this.rangeEnd = rangeEnd; }
    public void setCurrentValue(long currentValue) { this.currentValue = currentValue; }
}

