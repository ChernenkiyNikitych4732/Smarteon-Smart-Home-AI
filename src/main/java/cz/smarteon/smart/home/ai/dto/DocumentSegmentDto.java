package cz.smarteon.smart.home.ai.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DocumentSegmentDto {
    private Long id;
    private String segmentType;
    private String content;
    private int segmentOrder;
    private String metadata;

}