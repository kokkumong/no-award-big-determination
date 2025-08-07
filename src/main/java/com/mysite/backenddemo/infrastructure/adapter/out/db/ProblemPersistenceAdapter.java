package com.mysite.backenddemo.infrastructure.adapter.out.db;

import com.mysite.backenddemo.domain.model.Problem;
import com.mysite.backenddemo.domain.port.out.LoadProblemPort;
import com.mysite.backenddemo.domain.port.out.SaveProblemPort;
import com.mysite.backenddemo.domain.port.out.UpdateProblemPort;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProblemPersistenceAdapter implements SaveProblemPort, LoadProblemPort, UpdateProblemPort {
    private final ProblemJpaRepository repository;

    @Override
    public Problem save(Problem problem){
        return repository.save(ProblemEntity.fromDomain(problem)).toDomain();
    }
    @Override
    public Optional<Problem> loadById(Integer id) {
        return repository.findById(id).map(ProblemEntity::toDomain);
    }

    @Override
    public List<Problem> loadAll() {
        return repository.findAll().stream().map(ProblemEntity::toDomain).toList();
    }

    @Override
    public void markSolved(Integer id) {
        ProblemEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("문제를 찾을 수 없습니다."));
        entity.setSolved(true);
        repository.save(entity);
    }
}
