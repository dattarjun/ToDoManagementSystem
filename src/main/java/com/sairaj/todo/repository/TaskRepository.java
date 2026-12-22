
package com.sairaj.todo.repository;

import com.sairaj.todo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    boolean existsByCategory_Id(Long categoryId);

    List<Task> findByCategory_Id(Long categoryId);

    List<Task> findByCompleted(boolean completed);

    List<Task> findByCategory_IdAndCompleted(
            Long categoryId,
            boolean completed
    );

}
