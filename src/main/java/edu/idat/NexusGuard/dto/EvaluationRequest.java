package edu.idat.NexusGuard.dto;

public class EvaluationRequest {
    private String featureKey;
    private String userRole;
    private Double monthlyIncome;

    public EvaluationRequest() {
    }

    public EvaluationRequest(String userRole, Double monthlyIncome, String featureKey) {
        this.userRole = userRole;
        this.monthlyIncome = monthlyIncome;
        this.featureKey = featureKey;
    }

    public String getFeatureKey() {
        return featureKey;
    }

    public void setFeatureKey(String featureKey) {
        this.featureKey = featureKey;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public Double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(Double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }
}
