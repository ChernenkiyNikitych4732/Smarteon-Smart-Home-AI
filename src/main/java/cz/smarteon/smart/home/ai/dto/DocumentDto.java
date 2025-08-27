package cz.smarteon.smart.home.ai.dto;

import cz.smarteon.smart.home.ai.model.ProcessingStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
public class DocumentDto {
    private Long id;
    private String title;
    private String originalFileName;
    private String fileType;
    private String deviceType;
    private String manufacturer;
    private String documentRevision;
    private String sourceUrl;
    private List<DocumentSegmentDto> segments;
    private LocalDateTime uploadedAt;
    private LocalDateTime processedAt;
    private ProcessingStatus status;

}