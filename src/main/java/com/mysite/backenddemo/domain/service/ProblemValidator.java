package com.mysite.backenddemo.domain.service;

import com.mysite.backenddemo.exception.InvalidInputException;

public class ProblemValidator {
    public static void validateProblem(String content){
        if(content == null || content.trim().isEmpty()){
            throw new InvalidInputException("고민 내용을 입력해주세요.");
        }
    }
}
