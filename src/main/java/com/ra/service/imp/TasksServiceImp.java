package com.ra.service.imp;

import com.ra.model.entity.Tasks;
import com.ra.model.dto.TasksDto;
import com.ra.repository.TasksRepository;
import com.ra.service.TasksService;
import com.ra.service.UploadFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class TasksServiceImp implements TasksService {
    @Autowired
    private TasksRepository tasksRepository;

    @Autowired
    private UploadFile uploadFile;

    @Override
    public List<Tasks> findAll(int offset, int limit, String searchName) {
        return tasksRepository.findAll(offset, limit, searchName);
    }

    @Transactional
    @Override
    public boolean create(TasksDto taskDto) {
        if(taskDto != null){
            if(checkLocalData(taskDto.getDue_date())) {
                Tasks task = convertTaskDtoToTask(taskDto);
                tasksRepository.create(task);
            }
        }
        return false;
    }

    @Transactional
    @Override
    public boolean update(TasksDto tasks) {
        if(checkLocalData(tasks.getDue_date())) {
            Tasks t =  convertTaskDtoToTask(tasks);
            return tasksRepository.update(t);
        }
        return false;
    }

    @Transactional
    @Override
    public boolean delete(Tasks tasks) {
        if(tasks != null){
            if(tasks.getStatus() == 2){
                return tasksRepository.delete(tasks.getTask_id());
            }
        }
        return false;
    }

    @Override
    public Tasks findById(int id) {
        return tasksRepository.findById(id);
    }

    @Override
    public long countTask(String searchName) {
        return tasksRepository.countTasks(searchName);
    }

    public Tasks convertTaskDtoToTask(TasksDto tasksDto) {
        String imgUrl = uploadFile.uploadFile(tasksDto.getAttachment_url());
        return new Tasks(
                tasksDto.getTask_id(),
                tasksDto.getTask_name(),
                tasksDto.getAssignee_name(),
                tasksDto.getDue_date(),
                tasksDto.getPriority(),
                imgUrl,
                tasksDto.getDescription(),
                tasksDto.getStatus());
    }

    public boolean checkLocalData(LocalDate date){
        LocalDate today = LocalDate.now();
        int rs = date.compareTo(today);
        return rs > 0;
    }
}
