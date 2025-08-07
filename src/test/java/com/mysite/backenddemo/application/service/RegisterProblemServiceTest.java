package com.mysite.backenddemo.application.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.mysite.backenddemo.applicaion.service.RegisterProblemService;
import com.mysite.backenddemo.domain.model.Problem;
import com.mysite.backenddemo.domain.port.out.SaveProblemPort;
import com.mysite.backenddemo.exception.InvalidInputException;
import org.hibernate.engine.jdbc.spi.InvalidatableWrapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RegisterProblemServiceTest {
    private RegisterProblemService registerProblemService;
    private SaveProblemPort saveProblemPort;

    @BeforeEach
    void setUp(){
        saveProblemPort = mock(SaveProblemPort.class);
        registerProblemService = new RegisterProblemService(saveProblemPort);
    }

    @Test
    void registerProblem(){
        String content = "너무 어려워요.";
        Problem testProblem = new Problem(1, content, null, null, null, false);

        when(saveProblemPort.save(any())).thenReturn(testProblem);

        Problem result = registerProblemService.registerProblem(content);

        assertThat(result.getId()).isEqualTo(1);
        assertThat(result.getContent()).isEqualTo("너무 어려워요.");
    }

    @Test
    void noProblemEx(){
        String emptyContent = "";

        assertThatThrownBy(() -> registerProblemService.registerProblem(emptyContent))
                .isInstanceOf(InvalidInputException.class)
                .hasMessage("고민 내용을 입력해주세요.");
    }
}
