package cz.smarteon.smart.home.ai.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ContextReferenceDto {
    private Long id;
    private String documentTitle;
    private String segmentContent;
    private String sourceUrl;
    private float relevanceScore;

}