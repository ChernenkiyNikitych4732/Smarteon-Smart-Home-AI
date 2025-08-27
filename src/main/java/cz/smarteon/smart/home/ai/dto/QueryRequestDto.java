package cz.smarteon.smart.home.ai.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class QueryRequestDto {
    private Long id;
    private String question;
    private String context;
    private String sessionId;

}