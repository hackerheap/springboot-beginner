package com.learn.springboot.level07;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * (1) UNIT TEST — the fastest, most numerous kind.
 *
 * No Spring context here at all. We test TaskService in isolation by replacing
 * its only dependency (the repository) with a Mockito MOCK — a fake that returns
 * exactly what we tell it to. This lets us test our logic without a database.
 *
 *  @Mock         creates a fake TaskRepository
 *  @InjectMocks  builds a real TaskService and injects the mock into it
 *  when(...)     programs the mock's behaviour ("stubbing")
 *  verify(...)   asserts the mock was called as expected
 */
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    TaskRepository repository;

    @InjectMocks
    TaskService service;

    @Test
    void create_savesTaskWithGivenTitle() {
        // Arrange: make save() return whatever it was given.
        when(repository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        // Act
        Task result = service.create("Write tests");

        // Assert
        assertThat(result.getTitle()).isEqualTo("Write tests");
        assertThat(result.isDone()).isFalse();
        verify(repository).save(any(Task.class)); // we DID call the repository
    }

    @Test
    void findById_whenMissing_throwsNotFound() {
        when(repository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(42L))
                .isInstanceOf(TaskNotFoundException.class)
                .hasMessageContaining("42");
    }

    @Test
    void markDone_setsDoneToTrue() {
        Task task = new Task("Buy milk");
        when(repository.findById(1L)).thenReturn(Optional.of(task));
        when(repository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        Task result = service.markDone(1L);

        assertThat(result.isDone()).isTrue();
    }
}
