package com.mysite.backenddemo.infrastructure.adapter.in.web;

import com.mysite.backenddemo.domain.model.Problem;
import com.mysite.backenddemo.domain.port.in.GetProblemUseCase;
import com.mysite.backenddemo.domain.port.in.MarkProblemSolvedUseCase;
import com.mysite.backenddemo.domain.port.in.RegisterProblemUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/problems")
@RequiredArgsConstructor
public class ProblemController {
    private final RegisterProblemUseCase registerProblemUseCase;
    private final GetProblemUseCase getProblemUseCase;
    private final MarkProblemSolvedUseCase markProblemSolvedUseCase;

    @PostMapping
    public ResponseEntity<Problem> register(@RequestBody String content) {
        return ResponseEntity.ok(registerProblemUseCase.registerProblem(content));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Problem> getOne(@PathVariable Integer id){
        return ResponseEntity.ok(getProblemUseCase.getProblemById(id));
    }

    @GetMapping
    public ResponseEntity<List<Problem>> getAll(){
        return ResponseEntity.ok(getProblemUseCase.getAllProblems());
    }

    @PatchMapping("/{id}/solve")
    public ResponseEntity<Void> markSolved(@PathVariable Integer id){
        markProblemSolvedUseCase.markSolved(id);
        return ResponseEntity.noContent().build();
    }
}
