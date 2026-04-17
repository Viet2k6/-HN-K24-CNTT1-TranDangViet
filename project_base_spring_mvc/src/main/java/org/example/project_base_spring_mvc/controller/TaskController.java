package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private final List<TaskItem> taskItems = new ArrayList<>();
    public TaskController() {
        taskItems.add(new TaskItem(UUID.randomUUID().toString(), "Học Java", LocalDate.now().plusDays(2), "HIGH"));
        taskItems.add(new TaskItem(UUID.randomUUID().toString(), "Làm bài tập về nhà", LocalDate.now().plusDays(1), "MEDIUM"));
        taskItems.add(new TaskItem(UUID.randomUUID().toString(), "Đi shopping", LocalDate.now().plusDays(3), "LOW"));
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskItems);
        return "task-list";
    }

    @GetMapping("/add")
    public String showAddTaskForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/add")
    public String addTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "task-form";
        }
        taskItem.setId(UUID.randomUUID().toString());
        taskItems.add(taskItem);
        return "redirect:/tasks";
    }
}
