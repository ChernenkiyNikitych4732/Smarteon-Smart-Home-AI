package cz.smarteon.smart.home.ai.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class QueryResponseDto {
    private Long id;
    private String answer;
    private List<ContextReferenceDto> contextReferences;
    private String sessionId;
    private String responseId;

}