package com.mysite.backenddemo.applicaion.service;


import com.mysite.backenddemo.domain.model.Problem;
import com.mysite.backenddemo.domain.port.in.RegisterProblemUseCase;
import com.mysite.backenddemo.domain.port.out.SaveProblemPort;
import com.mysite.backenddemo.domain.service.ProblemValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterProblemService implements RegisterProblemUseCase {
    private final SaveProblemPort saveProblemPort;

    @Override
    public Problem registerProblem(String content){
        ProblemValidator.validateProblem(content); //입력값 검증
        Problem problem = new Problem(null, content, null, null, null, false); //도메인 객체 생성
        return saveProblemPort.save(problem); //DB 저장
    }
}
