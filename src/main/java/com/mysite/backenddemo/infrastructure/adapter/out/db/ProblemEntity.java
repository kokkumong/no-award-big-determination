package com.mysite.backenddemo.infrastructure.adapter.out.db;

import com.mysite.backenddemo.domain.model.Problem;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="problems")
@Data
public class ProblemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String content;
    private String title;
    private String sorted;
    private String solution;
    private boolean solved;

    public Problem toDomain(){
        return new Problem(id, content, title, sorted, solution, solved);
    }

    public static ProblemEntity fromDomain(Problem problem){
        ProblemEntity entity = new ProblemEntity();
        entity.setId(problem.getId());
        entity.setContent(problem.getContent());
        entity.setTitle(problem.getTitle());
        entity.setSorted(problem.getSorted());
        entity.setSolution(problem.getSolution());
        entity.setSolved(problem.isSolved());
        return entity;
    }
}

