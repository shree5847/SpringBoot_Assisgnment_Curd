package com.assignment.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.assignment.entity.Assignment;
import com.assignment.repository.AssignmentRepository;

@Controller//that handles HTTP requests
public class AssignmentController {

    @Autowired
    AssignmentRepository repository;

    @GetMapping("/")
    public String loadMain() {
        return "main.html";
    }

    @GetMapping("/insert")
    public String loadInsertForm() {
        return "insert.html";
    }

    @PostMapping("/insert")
    public String saveRecord(Assignment assignment, ModelMap map) {
        repository.save(assignment);
        map.put("message", "Assignment Added Successfully");
        return "main.html";
    }

    @GetMapping("/fetch")
    public String fetch(ModelMap map) {
        List<Assignment> assignments = repository.findAll();
        if (assignments.isEmpty()) {
            map.put("message", "No Records Present");
            return "main.html";
        }
        map.put("assignments", assignments);
        return "fetch.html";
    }

    @GetMapping("/delete")
    public String deleteById(@RequestParam long id) {
        repository.deleteById(id);
        return "redirect:/fetch";
    }

    @GetMapping("/edit")
    public String loadEditForm(@RequestParam long id, ModelMap map) {
        Assignment assignment = repository.findById(id).orElse(null);
        if (assignment == null) {
            map.put("message", "Assignment Not Found");
            return "main.html";
        }
        map.put("assignment", assignment);
        return "update.html";
    }

    @PostMapping("/update")
    public String updateAssignment(Assignment updatedAssignment, ModelMap map) {
        repository.save(updatedAssignment);
        map.put("message", "Assignment Updated Successfully");
        return "main.html";
    }
}
