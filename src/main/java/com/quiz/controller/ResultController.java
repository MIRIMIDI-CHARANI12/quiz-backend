package com.quiz.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.model.Result;
import com.quiz.repository.ResultRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ResultController {

    private final ResultRepository resultRepo;

    @PostMapping
    public Object save(@RequestBody Result result) {
        return resultRepo.save(result);
    }
}