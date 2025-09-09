package com.ra.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Tasks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int task_id;
    @Column(name = "task_name", nullable = false, length = 100, unique = true)
    private String task_name;
    @Column(name = "assignee_name", nullable = false, length = 100)
    private String assignee_name;
    @Column(name = "due_date", nullable = false, columnDefinition = "date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate due_date;
    @Column(name = "priority", nullable = false, length = 20)
    private String priority;
    @Column(name = "attachment_url", nullable = false, length = 255)
    private String attachment_url;
    @Column(name = "description", columnDefinition = "text")
    private String description;
    @Column(name = "status", columnDefinition = "tinyint default 0")
    private byte status;
}
