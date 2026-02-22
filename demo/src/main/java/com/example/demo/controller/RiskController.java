package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.demo.entity.RiskSummary;
import com.example.demo.repository.RiskSummaryRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;


@RestController
@RequestMapping("/api")
@CrossOrigin
public class RiskController {

    private final RiskSummaryRepository repository;
    @PersistenceContext
    private EntityManager entityManager;


    public RiskController(RiskSummaryRepository repository) {
        this.repository = repository;
    }
    @GetMapping("/risk-summary/class/{className}")
    public List<RiskSummary> getByClass(@PathVariable String className) {
        return repository.findByClass(className);
    }

    @GetMapping("/risk-summary")
    public List<RiskSummary> getAllRisk() {
        return repository.findAll();
    }

    @GetMapping("/risk-summary/{level}")
    public List<RiskSummary> getByRiskLevel(@PathVariable String level) {
        return repository.findByRiskLevel(level);
    }

    @PutMapping("/risk-recalculate")
@Transactional
public String recalculateRisk() {

    entityManager.createNativeQuery("TRUNCATE TABLE risk_summary").executeUpdate();

    entityManager.createNativeQuery("""
        INSERT INTO risk_summary (emis_id, risk_score, risk_level, risk_reason)
        SELECT
          s.emis_id,
          (
            CASE WHEN a.attendance_percentage < 75 THEN 3 ELSE 0 END +
            CASE WHEN ass.marks < 40 THEN 3 ELSE 0 END +
            CASE WHEN ass.attempts_used = 3 THEN 2 ELSE 0 END +
            CASE WHEN f.fees_status = 'Pending' THEN 1 ELSE 0 END
          ),
          CASE
            WHEN (
              CASE WHEN a.attendance_percentage < 75 THEN 3 ELSE 0 END +
              CASE WHEN ass.marks < 40 THEN 3 ELSE 0 END +
              CASE WHEN ass.attempts_used = 3 THEN 2 ELSE 0 END +
              CASE WHEN f.fees_status = 'Pending' THEN 1 ELSE 0 END
            ) >= 6 THEN 'High'
            WHEN (
              CASE WHEN a.attendance_percentage < 75 THEN 3 ELSE 0 END +
              CASE WHEN ass.marks < 40 THEN 3 ELSE 0 END +
              CASE WHEN ass.attempts_used = 3 THEN 2 ELSE 0 END +
              CASE WHEN f.fees_status = 'Pending' THEN 1 ELSE 0 END
            ) >= 3 THEN 'Medium'
            ELSE 'Low'
          END,
          CONCAT(
            IF(a.attendance_percentage < 75, 'Low Attendance; ', ''),
            IF(ass.marks < 40, 'Low Marks; ', ''),
            IF(ass.attempts_used = 3, 'Max Attempts Used; ', ''),
            IF(f.fees_status = 'Pending', 'Fees Pending', '')
          )
        FROM students s
        JOIN attendance a ON s.emis_id = a.emis_id
        JOIN assessments ass ON s.emis_id = ass.emis_id
        JOIN fees f ON s.emis_id = f.emis_id
    """).executeUpdate();

    return "Risk recalculated successfully";
}


}
