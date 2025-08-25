package com.example.demo.repository;

import com.example.demo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TodoRepository extends JpaRepository<Todo, Long>{
     // No need to write code — CRUD methods come from JpaRepository

     List<Todo> findByTitleContainingIgnoreCase(String title);
}
