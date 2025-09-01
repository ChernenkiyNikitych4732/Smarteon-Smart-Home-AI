package cz.smarteon.smart.home.ai.dto;

import java.util.List;

public class QueryResponseDto {
    private Long id;
    private String answer;
    private List<ContextReferenceDto> contextReferences;
    private String sessionId;
    private String responseId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<ContextReferenceDto> getContextReferences() {
        return contextReferences;
    }

    public void setContextReferences(List<ContextReferenceDto> contextReferences) {
        this.contextReferences = contextReferences;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getResponseId() {
        return responseId;
    }

    public void setResponseId(String responseId) {
        this.responseId = responseId;
    }
}