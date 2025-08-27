package cz.smarteon.smart.home.ai.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class FeedbackDto {
    private Long id;
    private String responseId;
    private int rating;
    private String comments;
    private String improvementSuggestions;
    private LocalDateTime submittedAt;
    private String sessionId;

}