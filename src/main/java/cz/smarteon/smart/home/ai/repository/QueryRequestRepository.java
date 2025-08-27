package cz.smarteon.smart.home.ai.repository;

import cz.smarteon.smart.home.ai.model.QueryRequest;
import java.util.List;
import java.util.Optional;

public interface QueryRequestRepository {
    List<QueryRequest> findAll();
    Optional<QueryRequest> findById(Long id);
    QueryRequest save(QueryRequest queryRequest);
    void deleteById(Long id);
    boolean existsById(Long id);
    List<QueryRequest> findBySessionId(String sessionId);
    long count();
}