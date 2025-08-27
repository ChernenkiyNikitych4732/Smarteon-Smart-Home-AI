package cz.smarteon.smart.home.ai.repository;

import cz.smarteon.smart.home.ai.model.Feedback;
import java.util.List;
import java.util.Optional;

public interface FeedbackRepository {
    List<Feedback> findAll();
    Optional<Feedback> findById(Long id);
    Feedback save(Feedback feedback);
    void deleteById(Long id);
    boolean existsById(Long id);
    boolean existsByResponseId(String responseId);
    List<Feedback> findBySessionId(String sessionId);
    long count();
}