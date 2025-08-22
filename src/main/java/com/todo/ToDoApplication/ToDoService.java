package com.todo.ToDoApplication;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ToDoService {

    ToDoRepo toDoRepo;
    public ToDoService(ToDoRepo toDoRepo)
    {
        this.toDoRepo = toDoRepo;
    }
    public String getMessage()
    {
        return "I am doing fine";
    }

    public ToDo create(ToDo toDo)
    {
        return toDoRepo.save(toDo);
    }

    public List<ToDo> getAllByAssigne(ToDo to)
    {
        return toDoRepo.findAllByAssigne(to.getAssigne());
    }

    public List<TaskSummary> getByAssgine(ToDo toDo)
    {
        return toDoRepo.findByAssigne(toDo.getAssigne(),TaskSummary.class);
    }

    public List<TaskSummary> getByPriority(ToDo toDo)
    {
        return toDoRepo.findByPriority(toDo.getPriority(),TaskSummary.class);
    }




}

