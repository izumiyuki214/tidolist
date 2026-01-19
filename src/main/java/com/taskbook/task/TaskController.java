package com.taskbook.task;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String list(@RequestParam(name = "sort", defaultValue = "created") String sort, Model model) {
        model.addAttribute("tasks", service.list(sort));
        model.addAttribute("sort", sort);
        return "task/list";
    }

    @GetMapping("/tasks/new")
    public String createForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("mode", "create");
        return "task/form";
    }

    @PostMapping("/tasks")
    public String create(@Valid @ModelAttribute("task") Task task, BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "task/form";
        }
        service.save(task);
        redirectAttributes.addFlashAttribute("message", "Task added.");
        return "redirect:/";
    }

    @GetMapping("/tasks/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Task task = service.find(id).orElseThrow();
        model.addAttribute("task", task);
        model.addAttribute("mode", "edit");
        return "task/form";
    }

    @PostMapping("/tasks/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("task") Task task,
                         BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "task/form";
        }
        task.setId(id);
        service.save(task);
        redirectAttributes.addFlashAttribute("message", "Task updated.");
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/toggle")
    public String toggle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        service.toggleCompleted(id);
        redirectAttributes.addFlashAttribute("message", "Status updated.");
        return "redirect:/";
    }
}
