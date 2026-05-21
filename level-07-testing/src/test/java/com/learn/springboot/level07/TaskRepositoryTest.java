package com.learn.springboot.level07;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

/**
 * (3) DATA SLICE TEST — tests the repository against a REAL (in-memory) database.
 *
 * @DataJpaTest starts only the JPA slice: entities, repositories, and an embedded
 * H2 database. It's perfect for verifying that your derived queries and mappings
 * actually behave correctly against SQL. Each test runs in a transaction that is
 * ROLLED BACK afterward, so tests stay independent and the DB stays clean.
 */
@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    TaskRepository repository;

    @Test
    void findByDone_returnsOnlyMatchingTasks() {
        Task doneTask = new Task("Finished");
        doneTask.setDone(true);
        repository.save(doneTask);
        repository.save(new Task("Still open")); // done = false

        List<Task> done = repository.findByDone(true);

        assertThat(done).hasSize(1);
        assertThat(done.get(0).getTitle()).isEqualTo("Finished");
    }

    @Test
    void save_assignsGeneratedId() {
        Task saved = repository.save(new Task("anything"));
        assertThat(saved.getId()).isNotNull();
    }
}
