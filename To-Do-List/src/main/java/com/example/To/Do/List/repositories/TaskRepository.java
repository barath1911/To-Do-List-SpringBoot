package com.example.To.Do.List.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.To.Do.List.models.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

	Task findByTask(String task);
    List<Task> findByCompletedTrue();
    List<Task> findByCompletedFalse();
}
