package cz.smarteon.smart.home.ai.model;

import java.util.List;

public class QueryResponse {

    private String responseId;
    private String sessionId;
    private String answer;
    private List<ContextReference> contextReferences;

    public String getResponseId() {
        return responseId;
    }

    public void setResponseId(String responseId) {
        this.responseId = responseId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<ContextReference> getContextReferences() {
        return contextReferences;
    }

    public void setContextReferences(List<ContextReference> contextReferences) {
        this.contextReferences = contextReferences;
    }
}
