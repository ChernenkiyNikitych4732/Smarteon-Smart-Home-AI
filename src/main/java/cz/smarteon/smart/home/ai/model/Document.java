package cz.smarteon.smart.home.ai.model;

import java.time.LocalDateTime;
import java.util.List;

public class Document {

    private String id;
    private String originalFileName;
    private String fileType;
    private ProcessingStatus status;
    private LocalDateTime uploadedAt;
    private LocalDateTime processedAt;
    private List<DocumentSegment> segments;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public ProcessingStatus getStatus() {
        return status;
    }

    public void setStatus(ProcessingStatus status) {
        this.status = status;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public LocalDateTime getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(LocalDateTime processedAt) {
        this.processedAt = processedAt;
    }

    public List<DocumentSegment> getSegments() {
        return segments;
    }

    public void setSegments(List<DocumentSegment> segments) {
        this.segments = segments;
    }
}
