package com.learn.springboot.level10.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.springboot.level10.domain.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
