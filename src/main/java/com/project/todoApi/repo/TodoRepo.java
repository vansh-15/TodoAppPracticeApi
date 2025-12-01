package com.project.todoApi.repo;

import com.project.todoApi.model.TodoModel;
import jakarta.persistence.Table;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepo extends JpaRepository<TodoModel,Integer> {



}
