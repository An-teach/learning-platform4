package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.entity.User;
import com.example.demo.service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/course")
    public ResponseEntity<Course> createCourse(@RequestParam Long teacherId, @RequestBody Course course) {
        Course published = teacherService.publishCourse(teacherId, course);
        return ResponseEntity.ok(published);
    }

    @GetMapping("/course/{courseId}/students")
    public ResponseEntity<List<User>> viewStudents(@PathVariable Long courseId) {
        List<User> students = teacherService.getCourseStudents(courseId);
        return ResponseEntity.ok(students);
    }
    
    @GetMapping("/courses/{teacherId}")
    public ResponseEntity<List<Course>> getTeacherCourses(@PathVariable Long teacherId) {
        List<Course> courses = teacherService.getCoursesByTeacherId(teacherId);
        return ResponseEntity.ok(courses);
    }
}