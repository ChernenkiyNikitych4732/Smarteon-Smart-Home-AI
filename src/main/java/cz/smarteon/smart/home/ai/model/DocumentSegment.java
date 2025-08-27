package cz.smarteon.smart.home.ai.model;

public class DocumentSegment {

    private String id;
    private String segmentType;   // <- тип сегмента (PARAGRAPH, HEADING, TABLE_ROW и т.д.)
    private String content;       // <- текст сегмента
    private int segmentOrder;     // <- порядок сегмента в документе

    // --- Getters and Setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSegmentType() {
        return segmentType;
    }

    public void setSegmentType(String segmentType) {
        this.segmentType = segmentType;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getSegmentOrder() {
        return segmentOrder;
    }

    public void setSegmentOrder(int segmentOrder) {
        this.segmentOrder = segmentOrder;
    }
}
