package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "risk_summary")
public class RiskSummary {

    @Id
    @Column(name = "emis_id")
    private String emisId;

    @Column(name = "risk_score")
    private int riskScore;

    @Column(name = "risk_level")
    private String riskLevel;

    @Column(name = "risk_reason")
    private String riskReason;

    // Getters & Setters
    public String getEmisId() {
        return emisId;
    }

    public void setEmisId(String emisId) {
        this.emisId = emisId;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getRiskReason() {
        return riskReason;
    }

    public void setRiskReason(String riskReason) {
        this.riskReason = riskReason;
    }
}
