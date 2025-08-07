package com.mysite.backenddemo.domain.port.out;

import com.mysite.backenddemo.domain.model.Problem;
import java.util.List;
import java.util.Optional;

public interface LoadProblemPort {
    Optional<Problem> loadById(Integer id);
    List<Problem> loadAll();
}
