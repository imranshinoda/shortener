package com.url.shortener.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.url.shortener.entity.DomainMetric;
import java.util.List;

public interface DomainMetricRepository
        extends JpaRepository<DomainMetric, String> {

    List<DomainMetric> findTop3ByOrderByCountDesc();
}
