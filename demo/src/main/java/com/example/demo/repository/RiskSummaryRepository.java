package com.example.demo.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.RiskSummary;
import java.util.List;

public interface RiskSummaryRepository extends JpaRepository<RiskSummary, String> {

    List<RiskSummary> findByRiskLevel(String riskLevel);

    @Query(value = """
        SELECT r.* 
        FROM risk_summary r
        JOIN students s ON r.emis_id = s.emis_id
        WHERE s.class = :className
        """, nativeQuery = true)
    List<RiskSummary> findByClass(@Param("className") String className);
}
