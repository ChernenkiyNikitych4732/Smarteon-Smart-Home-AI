package cz.smarteon.smart.home.ai.repository;

import cz.smarteon.smart.home.ai.model.QueryResponse;
import java.util.List;
import java.util.Optional;

public interface QueryResponseRepository {
    List<QueryResponse> findAll();
    Optional<QueryResponse> findById(Long id);
    QueryResponse save(QueryResponse queryResponse);
    void deleteById(Long id);
    boolean existsById(Long id);
    boolean existsByResponseId(String responseId);
    Optional<QueryResponse> findByResponseId(String responseId);
    List<QueryResponse> findBySessionId(String sessionId);
    long count();
}