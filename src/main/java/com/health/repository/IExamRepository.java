package com.health.repository;

import com.health.model.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IExamRepository extends IGenericRepository<Exam,Integer> {
}
