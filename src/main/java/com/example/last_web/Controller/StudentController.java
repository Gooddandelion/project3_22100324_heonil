package com.example.last_web.Controller;

import com.example.last_web.DTO.StudentDTO;
import com.example.last_web.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("students", service.list());
        return "student_list";
    }

    @GetMapping("/form")
    public String form(@RequestParam(required = false) Integer id, Model model) {
        if (id != null) {
            model.addAttribute("student", service.detail(id));
        }
        return "student_form";
    }

    @PostMapping("/save")
    public String save(StudentDTO dto) {
        if (dto.getId() == 0) service.insert(dto);
        else service.update(dto);
        return "redirect:/student/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam int id) {
        service.delete(id);
        return "redirect:/student/list";
    }
}