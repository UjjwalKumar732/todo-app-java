package com.example.todo.repository;

import com.example.todo.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
    // You can add custom query methods here, for example:
    // List<Task> findByCompleted(boolean completed);
}
