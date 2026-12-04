package com.interview.loandesk.risk;

/** Response body of {@code POST /api/risk-checks}. */
class RiskCheckResponse {

    private long applicationId;
    private Integer score;

    public long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(long applicationId) {
        this.applicationId = applicationId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
