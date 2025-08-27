package cz.smarteon.smart.home.ai.repository;

import cz.smarteon.smart.home.ai.model.Document;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {
    List<Document> findAll();
    Optional<Document> findById(Long id);
    Document save(Document document);
    void deleteById(Long id);
    boolean existsById(Long id);
    boolean existsByOriginalFileName(String originalFileName);
    long count();
}