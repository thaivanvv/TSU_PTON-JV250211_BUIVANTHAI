package com.ra.repository;

import com.ra.model.entity.Tasks;

import java.util.List;

public interface TasksRepository {
    List<Tasks> findAll(int offset, int limit,String searchName);
    boolean create(Tasks tasks);
    boolean update(Tasks tasks);
    boolean delete(int id);
    Tasks findById(int id);
    long countTasks(String searchName);
}
