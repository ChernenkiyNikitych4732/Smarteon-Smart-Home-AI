package cz.smarteon.smart.home.ai.repository;

import cz.smarteon.smart.home.ai.model.DocumentSegment;
import java.util.List;
import java.util.Optional;

public interface DocumentSegmentRepository {
    List<DocumentSegment> findAll();
    Optional<DocumentSegment> findById(Long id);
    DocumentSegment save(DocumentSegment segment);
    void deleteById(Long id);
    boolean existsById(Long id);
    List<DocumentSegment> findByDocumentId(Long documentId);
    long count();
}