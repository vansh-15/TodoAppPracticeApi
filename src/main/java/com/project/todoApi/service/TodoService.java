package com.project.todoApi.service;

import com.project.todoApi.model.TodoModel;
import com.project.todoApi.model.UserModel;
import com.project.todoApi.repo.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepo repo;

    public List<TodoModel> getAllTasks() {
        return repo.findAll();
    }

    public TodoModel getTaskById(int id) {
        return repo.findById(id).orElse(null);
    }

    public TodoModel addTask(TodoModel task) {
        return repo.save(task);
    }

    public TodoModel editTask(TodoModel task) {
        return repo.save(task);
    }

    public boolean deleteTask(int id) {
        TodoModel task=repo.findById(id).orElse(null);
        if(task==null){
            return false;
        }
        repo.delete(task);
        return true;
    }
}
