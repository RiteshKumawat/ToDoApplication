package com.todo.ToDoApplication;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ToDoController {

    ToDoService toDoService;

    public ToDoController(ToDoService toDoService)
    {
        this.toDoService = toDoService;
    }

    @GetMapping("test/{userid}")
    public String test(@PathVariable("userid") String k)
{
    return toDoService.getMessage();
}

    @PostMapping("/createTask")
@ResponseStatus(HttpStatus.CREATED)
    public ToDo create(@RequestBody ToDo toDo)
{
    System.out.println("Data : "+toDo);
    return toDoService.create(toDo);
}

        @GetMapping("/getTasks")
    @ResponseStatus(HttpStatus.OK)
    public List<ToDo> getTasks(@RequestBody ToDo toDo)
    {
        System.out.println("request : "+toDo);
        return toDoService.getAllByAssigne(toDo);
    }

        @GetMapping("/getTasksByAssigne")
    @ResponseStatus(HttpStatus.OK)
    public List<TaskSummary> getByAssgine(@RequestBody ToDo toDo)
    {
        System.out.println("Assigne : "+toDo);
        return toDoService.getByAssgine(toDo);
    }

    @GetMapping("/getTasksByPriority")
    @ResponseStatus(HttpStatus.OK)
    public List<TaskSummary> getTasksByPriority(@RequestBody ToDo toDo)
    {
        System.out.println("Priority : "+toDo);
        return toDoService.getByPriority(toDo);
    }


}
