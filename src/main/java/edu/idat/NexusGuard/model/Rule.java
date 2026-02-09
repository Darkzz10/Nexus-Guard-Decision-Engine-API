package edu.idat.NexusGuard.model;

import jakarta.persistence.*;


@Entity
@Table(name = "rules")

public class Rule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String featureKey;
    private String requiredRole;
    private Double minIncome;       //el ingreso minimo para la desicion
    private boolean active;

    public Rule() {
    }

    public Rule(Long id, String featureKey, String requiredRole, Double minIncome, boolean active) {
        this.id = id;
        this.featureKey = featureKey;
        this.requiredRole = requiredRole;
        this.minIncome = minIncome;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFeatureKey() {
        return featureKey;
    }

    public void setFeatureKey(String featureKey) {
        this.featureKey = featureKey;
    }

    public String getRequiredRole() {
        return requiredRole;
    }

    public void setRequiredRole(String requiredRole) {
        this.requiredRole = requiredRole;
    }

    public boolean isActive() {
        return active;
    }


    public void setActive(boolean active) {
        this.active = active;
    }

    public Double getMinIncome() {
        return minIncome;
    }

    public void setMinIncome(Double minIncome) {
        this.minIncome = minIncome;
    }
}
