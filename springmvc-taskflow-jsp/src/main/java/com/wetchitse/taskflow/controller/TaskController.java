package com.wetchitse.taskflow.controller;

import com.wetchitse.taskflow.entity.Task;
import com.wetchitse.taskflow.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {
    private final TaskService service; public TaskController(TaskService service){this.service=service;}

    @GetMapping({"/","/dashboard"})
    public String dashboard(Model model){
        model.addAttribute("tasks",service.findAll()); model.addAttribute("total",service.total());
        model.addAttribute("todo",service.todo()); model.addAttribute("doing",service.doing()); model.addAttribute("done",service.done());
        return "dashboard";
    }
    @GetMapping("/tasks") public String list(Model model){model.addAttribute("tasks",service.findAll());return "task/list";}
    @GetMapping("/tasks/new") public String create(Model model){model.addAttribute("task",new Task());return "task/form";}
    @GetMapping("/tasks/edit/{id}") public String edit(@PathVariable Long id,Model model){model.addAttribute("task",service.findById(id));return "task/form";}
    @PostMapping("/tasks/save") public String save(@ModelAttribute Task task){service.save(task);return "redirect:/tasks";}
    @PostMapping("/tasks/delete/{id}") public String delete(@PathVariable Long id){service.delete(id);return "redirect:/tasks";}
    @PostMapping("/tasks/status/{id}") public String status(@PathVariable Long id,@RequestParam String status){service.changeStatus(id,status);return "redirect:/tasks";}
}
