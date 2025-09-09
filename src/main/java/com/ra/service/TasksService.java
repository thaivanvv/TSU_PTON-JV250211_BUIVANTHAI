package com.ra.service;

import com.ra.model.entity.Tasks;
import com.ra.model.dto.TasksDto;

import java.util.List;

public interface TasksService {
    List<Tasks> findAll(int offset, int limit, String searchName);
    boolean create(TasksDto tasks);
    boolean update(TasksDto tasks);
    boolean delete(Tasks tasks);
    Tasks findById(int id);
    long countTask(String searchName);
}
