package com.devTanmay.todoapp.repository;

import com.devTanmay.todoapp.entity.ToDoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRepository extends JpaRepository<ToDoEntity, Long> {
}
