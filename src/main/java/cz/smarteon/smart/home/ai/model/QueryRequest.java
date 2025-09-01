package cz.smarteon.smart.home.ai.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class QueryRequest {

    @JsonProperty("dotaz")
    private String question;

    @JsonProperty("kontext")
    private String context;

    @JsonProperty("realizace")
    private String sessionId;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
