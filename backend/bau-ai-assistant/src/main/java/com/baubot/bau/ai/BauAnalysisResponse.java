package com.baubot.bau.ai;

import java.util.List;

public class BauAnalysisResponse {
    private String summary;
    private String possibleCause;
    private List<String> recommendedChecks;
    private List<String> suggestedSql;
    private String nextAction;

    public BauAnalysisResponse() {
    }

    public BauAnalysisResponse(String summary, String possibleCause, List<String> recommendedChecks,
                               List<String> suggestedSql, String nextAction) {
        this.summary = summary;
        this.possibleCause = possibleCause;
        this.recommendedChecks = recommendedChecks;
        this.suggestedSql = suggestedSql;
        this.nextAction = nextAction;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getPossibleCause() {
        return possibleCause;
    }

    public void setPossibleCause(String possibleCause) {
        this.possibleCause = possibleCause;
    }

    public List<String> getRecommendedChecks() {
        return recommendedChecks;
    }

    public void setRecommendedChecks(List<String> recommendedChecks) {
        this.recommendedChecks = recommendedChecks;
    }

    public List<String> getSuggestedSql() {
        return suggestedSql;
    }

    public void setSuggestedSql(List<String> suggestedSql) {
        this.suggestedSql = suggestedSql;
    }

    public String getNextAction() {
        return nextAction;
    }

    public void setNextAction(String nextAction) {
        this.nextAction = nextAction;
    }
}
