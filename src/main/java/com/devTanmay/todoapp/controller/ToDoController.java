package com.devTanmay.todoapp.controller;

import com.devTanmay.todoapp.entity.ToDoEntity;
import com.devTanmay.todoapp.repository.ToDoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ToDoController {

    private final ToDoRepository todoRepository;

    // HOME PAGE WITH PAGINATION
    @GetMapping({"/", "/home"})
    public String showHomePage(
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        int pageSize = 5;
        Pageable pageable = PageRequest.of(page, pageSize);

        Page<ToDoEntity> todoPage = todoRepository.findAll(pageable);

        model.addAttribute("todos", todoPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", todoPage.getTotalPages());

        return "index";
    }


    // ADD TODO
    @PostMapping("/add")
    public String addTodo(@RequestParam String title) {
        ToDoEntity todo = ToDoEntity.builder()
                .title(title)
                .completed(false)
                .build();

        todoRepository.save(todo);
        return "redirect:/";
    }

    // TOGGLE COMPLETED
    @GetMapping("/update/{id}")
    public String toggleCompleted(@PathVariable Long id) {
        ToDoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setCompleted(!todo.isCompleted());
        todoRepository.save(todo);
        return "redirect:/";
    }

    // LOAD EDIT PAGE
    @GetMapping("/edit/{id}")
    public String editTodo(@PathVariable Long id, Model model) {
        ToDoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        model.addAttribute("todo", todo);
        model.addAttribute("todos", todoRepository.findAll());
        return "index";
    }

    // UPDATE TODO TITLE
    @PostMapping("/update")
    public String updateTodo(@RequestParam Long id,
                             @RequestParam String title) {
        ToDoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setTitle(title);
        todoRepository.save(todo);
        return "redirect:/";
    }

    // DELETE TODO
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoRepository.deleteById(id);
        return "redirect:/";
    }
}
