package com.in28minutes.springboot.controller;

import com.in28minutes.springboot.model.Course;
import com.in28minutes.springboot.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @RequestMapping("/students/{studentId}/courses")
    public List<Course> retrieveCoursesForStudent(@PathVariable String studentId) {
        List<Course> courses = studentService.retrieveCourses(studentId);

        // Fix: Ensure the collection is not null
        if (courses == null) {
            courses = List.of(); // Initialize to an empty list if null
        }

        return courses;
    }
}