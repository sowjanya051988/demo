

package com.example.demo.controller;

import com.example.demo.model.Todo;
import com.example.demo.dto.TodoDTO;
import com.example.demo.service.TodoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    public TodoDTO converTodoDTO(Todo todo) {
        return new TodoDTO(todo.getId(), todo.getTitle(), todo.isCompleted());
    }

    // GET: Fetch all todos
    @GetMapping
    public List<TodoDTO> getAllTodos() {
        return todoService.getAllTodos().stream()
            .map(this:: converTodoDTO)
            .toList();
    }

    // GET: Fetch todo by ID
    @GetMapping("/{id}")
    public TodoDTO getTodoById(@PathVariable Long id) {
        return converTodoDTO(todoService.getTodoById(id));
    }

    // POST: Create new todo
    @PostMapping
    public TodoDTO createTodo(@RequestBody TodoDTO TodoDTO) {
        // Convert DTO -> Entity to save it in the db
        Todo todo = new Todo(TodoDTO.getTitle(), TodoDTO.isCompleted());
        Todo saveTodo = todoService.saveTodo(todo);
        //after saving when sending response from api to FE again convert it to DTO
        return converTodoDTO(saveTodo);
    }

    // Put: Create new todo
    @PutMapping("/{id}")
    public TodoDTO updateTodo(@PathVariable Long id, @RequestBody TodoDTO TodoDTO) {
         // Convert DTO -> Entity to save it in the db
        Todo updatedTodo = new Todo(TodoDTO.getTitle(), TodoDTO.isCompleted());
        Todo updateTodo = todoService.updateTodo(id, updatedTodo);
        return converTodoDTO(updateTodo);
    }

    // Delete: Delete Mapping
    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    }
}

//Controller file without DTO
// package com.example.demo.controller;

// import com.example.demo.model.Todo;
// import com.example.demo.service.TodoService;
// import org.springframework.web.bind.annotation.*;
// import java.util.List;

// @RestController
// @RequestMapping("/api/todos")
// public class TodoController {

//     private TodoService todoService;

//     public TodoController(TodoService todoService) {
//         this.todoService = todoService;
//     }

//     // GET: Fetch all todos
//     @GetMapping
//     public List<Todo> getAllTodos() {
//         return todoService.getAllTodos();
//     }

//     // GET: Fetch todo by ID
//     @GetMapping("/{id}")
//     public Todo getTodoById(@PathVariable Long id) {
//         return todoService.getTodoById(id);
//     }

//     // POST: Create new todo
//     @PostMapping
//     public Todo createTodo(@RequestBody Todo todo) {
//         return todoService.saveTodo(todo);
//     }

//     // Put: Create new todo
//     @PutMapping("/{id}")
//     public Todo updateTodo(@PathVariable Long id, @RequestBody Todo todo) {
//         return todoService.updateTodo(id, todo);
//     }

//     // Delete: Delete Mapping
//     @DeleteMapping("/{id}")
//     public void deleteTodo(@PathVariable Long id) {
//         todoService.deleteTodo(id);
//     }
    
// }
