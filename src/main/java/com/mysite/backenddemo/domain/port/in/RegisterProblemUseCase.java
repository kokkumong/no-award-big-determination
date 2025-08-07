package com.mysite.backenddemo.domain.port.in;

import com.mysite.backenddemo.domain.model.Problem;

public interface RegisterProblemUseCase {
    Problem registerProblem(String content);
}
