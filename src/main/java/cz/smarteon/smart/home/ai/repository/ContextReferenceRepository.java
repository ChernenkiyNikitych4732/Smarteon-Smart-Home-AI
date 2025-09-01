package cz.smarteon.smart.home.ai.repository;

import cz.smarteon.smart.home.ai.model.ContextReference;
import java.util.List;
import java.util.Optional;

public interface ContextReferenceRepository {
    List<ContextReference> findAll();
    Optional<ContextReference> findById(long id);
    ContextReference save(ContextReference reference);
    void delete(Long id);
    boolean existsById(Long id);
    long count();
}
