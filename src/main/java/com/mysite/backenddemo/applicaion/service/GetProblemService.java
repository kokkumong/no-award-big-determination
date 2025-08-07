package com.mysite.backenddemo.applicaion.service;

import com.mysite.backenddemo.domain.model.Problem;
import com.mysite.backenddemo.domain.port.in.GetProblemUseCase;
import com.mysite.backenddemo.domain.port.out.LoadProblemPort;
import com.mysite.backenddemo.exception.DataNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetProblemService implements GetProblemUseCase {

    private final LoadProblemPort loadProblemPort;

    @Override
    public Problem getProblemById(Integer id){
        return loadProblemPort.loadById(id)
                .orElseThrow(() -> new DataNotFoundException("문제를 찾을 수 없습니다."));
    }

    @Override
    public List<Problem> getAllProblems(){
        return loadProblemPort.loadAll();
    }

}
