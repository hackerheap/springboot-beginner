package com.learn.springboot.level07;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

    /** Derived query — used to demonstrate @DataJpaTest. */
    List<Task> findByDone(boolean done);
}
