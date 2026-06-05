package com.quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quiz.model.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
}