package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Course;
import com.example.demo.entity.User;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UserRepository; 

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    public Course createCourse(Long teacherId, Course course) {
        User teacher = userRepository.findById(teacherId)
                .filter(u -> u.getRole().contains("TEACHER"))
                .orElseThrow(() -> new RuntimeException("找不到 ID 為 " + teacherId + " 的講師"));
        
        course.setTeacher(teacher);
        
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("找不到 ID 為 " + id + " 的課程"));
        
        existingCourse.setTitle(updatedCourse.getTitle());
        existingCourse.setPrice(updatedCourse.getPrice());
        
        return courseRepository.save(existingCourse);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}