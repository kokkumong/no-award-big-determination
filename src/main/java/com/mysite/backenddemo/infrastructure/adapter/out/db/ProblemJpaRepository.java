package com.mysite.backenddemo.infrastructure.adapter.out.db;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProblemJpaRepository extends JpaRepository<ProblemEntity, Integer> {
}
