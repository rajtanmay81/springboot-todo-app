package com.devTanmay.todoapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_todo_list")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ToDoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String title;

    @Column(nullable = false)
    private boolean completed;
}
