package com.ra.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TasksDto {
    private int task_id;
    @NotBlank(message = "Task_name can not empty")
    private String task_name;
    @NotBlank(message = "assignee_name can not empty")
    private String assignee_name;
    @NotNull(message = "due_date can not empty")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate due_date;
    private String priority;
    private MultipartFile attachment_url;
    private String description;
    private byte status;
}
