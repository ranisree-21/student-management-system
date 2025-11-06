package com.example.sms.controller;

import com.example.sms.entity.Student;
import com.example.sms.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentRepo repo;

    @GetMapping("/admin")
    public String adminLogin() {
        return "admin-login";
    }

    @PostMapping("/admin")
    public String adminLogin(@RequestParam String username, @RequestParam String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "redirect:/admin/dashboard";
        }
        return "admin-login";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("students", repo.findAll());
        return "admin-dashboard";
    }

    @GetMapping("/admin/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        model.addAttribute("student", repo.findById(id).orElse(null));
        return "edit-student";
    }

    @PostMapping("/admin/save")
    public String saveStudent(@ModelAttribute Student student) {
        repo.save(student);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/student")
    public String studentLogin() {
        return "student-login";
    }

    @PostMapping("/student")
    public String studentLogin(@RequestParam String studentId, @RequestParam String password, Model model) {
        Student student = repo.findByStudentId(studentId);
        if (student != null && student.getPassword().equals(password)) {
            model.addAttribute("student", student);
            return "student-dashboard";
        }
        return "student-login";
    }
}