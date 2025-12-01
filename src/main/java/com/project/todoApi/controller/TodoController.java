package com.project.todoApi.controller;

import com.project.todoApi.model.TodoModel;
import com.project.todoApi.model.UserModel;
import com.project.todoApi.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {

    @Autowired
    private TodoService service;

    @GetMapping("/task")
    public List<TodoModel> getAllTasks(){
        return service.getAllTasks();
    }

    @GetMapping("/task/{id}")
    public TodoModel getTaskById(@PathVariable int id){
        return service.getTaskById(id);
    }

    @PostMapping("/task")
    public TodoModel saveTask(@RequestBody TodoModel task){
        return service.addTask(task);
    }

    @PutMapping("/task")
    public TodoModel editTask(@RequestBody TodoModel task){
        return service.editTask(task);
    }

    @DeleteMapping("/task/{id}")
    public boolean deleteTask(@PathVariable int id){
        return service.deleteTask(id);
    }

}
