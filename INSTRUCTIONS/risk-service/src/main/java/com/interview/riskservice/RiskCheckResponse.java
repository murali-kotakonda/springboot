package com.interview.riskservice;

public class RiskCheckResponse {

    private final long applicationId;
    private final int score;

    public RiskCheckResponse(long applicationId, int score) {
        this.applicationId = applicationId;
        this.score = score;
    }

    public long getApplicationId() {
        return applicationId;
    }

    public int getScore() {
        return score;
    }
}
