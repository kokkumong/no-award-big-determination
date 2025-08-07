package com.mysite.backenddemo.applicaion.service;

import com.mysite.backenddemo.domain.port.in.MarkProblemSolvedUseCase;
import com.mysite.backenddemo.domain.port.out.UpdateProblemPort;
import com.mysite.backenddemo.exception.DataNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MarkProblemSolved implements MarkProblemSolvedUseCase {
    private final UpdateProblemPort updateProblemPort;

    @Override
    public void markSolved(Integer id){
        try {
            updateProblemPort.markSolved(id);
        }
        catch (Exception e){
            throw new DataNotFoundException("해결할 문제를 찾을 수 없습니다.");
        }
    }

}
