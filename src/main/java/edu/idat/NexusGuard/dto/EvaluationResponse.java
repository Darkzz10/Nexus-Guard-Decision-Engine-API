package edu.idat.NexusGuard.dto;

public class EvaluationResponse {
    private String feature;
    private String status;
    private String reason;

    public EvaluationResponse() {
    }

    public EvaluationResponse(String feature, String status, String reason) {
        this.feature = feature;
        this.status = status;
        this.reason = reason;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
