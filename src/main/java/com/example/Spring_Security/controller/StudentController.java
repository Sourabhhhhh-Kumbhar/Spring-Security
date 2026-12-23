package com.example.Spring_Security.controller;

import com.example.Spring_Security.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController
{
    List<Student> students = new ArrayList<>(List.of(
            new Student(1, "Sourabh", "Java"),
            new Student(2, "Op", "ko")
    ));

    @GetMapping("csrf-token")       //Creating the CSRF Token
    public CsrfToken getCsrfToken(HttpServletRequest request)
    {
        return(CsrfToken) request.getAttribute("_csrf");
    }

    @GetMapping("students")     //Printing The List
    public List<Student> getStudents()
    {
        return students;
    }

    @PostMapping("students")        //Adding The Custom Student
    public void addStudent(@RequestBody Student student)
    {
        students.add(student);
    }
}
