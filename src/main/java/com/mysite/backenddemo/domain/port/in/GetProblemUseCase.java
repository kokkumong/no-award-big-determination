package com.mysite.backenddemo.domain.port.in;

import com.mysite.backenddemo.domain.model.Problem;
import java.util.List;

public interface GetProblemUseCase {
    Problem getProblemById(Integer id);
    List<Problem> getAllProblems();
}
