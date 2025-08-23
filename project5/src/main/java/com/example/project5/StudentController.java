package com.example.projects;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.example.projects.StudentRepository;
import com.example.projects.Student;

@Controller
@RequestMapping("")
public class StudentController {
private final StudentRepository studentRepo;
 public StudentController(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }
 @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        return "students";
    }
}