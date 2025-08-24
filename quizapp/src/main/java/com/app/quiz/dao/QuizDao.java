package com.app.quiz.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.quiz.entity.Quiz;

public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
