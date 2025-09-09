package com.ra.controller;

import com.ra.model.entity.Tasks;
import com.ra.model.dto.TasksDto;
import com.ra.service.TasksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TasksController {
    @Autowired
    private TasksService tasksService;

    @GetMapping
    public String showTasks(@RequestParam(defaultValue = "1") int page,
                            @RequestParam(defaultValue = "5") int pageSize,
                            @RequestParam(defaultValue = "") String searchName,
                            Model model){
        int offset = (page - 1) * pageSize;
        List<Tasks> tasks = tasksService.findAll(offset,pageSize,searchName);
        int totalTask = (int)tasksService.countTask(searchName);
        int pageTotal = (int) Math.ceil((double) totalTask/pageSize);
        List<Integer> pages = new ArrayList<>();
        for(int i =0;i<pageTotal;i++){
            pages.add(i);
        }

        model.addAttribute("pages",pages);
        model.addAttribute("tasks",tasks);
        model.addAttribute("searchName",searchName);
        model.addAttribute("pageTotal",pageTotal);
        model.addAttribute("page",page);
        return "tasksList";
    }

    @GetMapping("/add")
    public String createTasks(Model model){
        model.addAttribute("task", new TasksDto());
        return  "addTask";
    }

    @PostMapping("/add")
    public String addTasks(@Valid @ModelAttribute("task") TasksDto task, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "addTask";
        }

        boolean rs = tasksService.create(task);

        if(!rs){
           model.addAttribute("task",task);
           return "addTask";
        }

        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable("id") int id, Model model){
        Tasks task = tasksService.findById(id);
        model.addAttribute("task",task);
        return "editTask";
    }

    @PostMapping("/edit")
    public String editTask(@Valid @ModelAttribute("task") TasksDto task, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "editTask";
        }

        boolean rs = tasksService.update(task);

        if(!rs){
            model.addAttribute("task",task);
            return "editTask";
        }

        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable("id") int id,
            RedirectAttributes redirectAttributes
            , Model model){
        Tasks task = tasksService.findById(id);
        boolean rs = tasksService.delete(task);
        if(!rs){
            redirectAttributes.addFlashAttribute("message","fail");
            return "redirect:/tasks";
        }

        return "redirect:/tasks";
    }
}
