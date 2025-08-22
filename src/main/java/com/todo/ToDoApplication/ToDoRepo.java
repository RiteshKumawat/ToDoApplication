package com.todo.ToDoApplication;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ToDoRepo extends JpaRepository<ToDo,Long> {

    List<ToDo> findAllByAssigne(String assigne);

   <T> List<T> findByPriority(int priority,Class<T> type);
   <T> List<T> findByAssigne(String assgine,Class<T> type);


}
