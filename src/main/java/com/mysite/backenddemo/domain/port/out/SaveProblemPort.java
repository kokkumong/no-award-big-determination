package com.mysite.backenddemo.domain.port.out;

import com.mysite.backenddemo.domain.model.Problem;

public interface SaveProblemPort {
    Problem save(Problem problem);
}
