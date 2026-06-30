package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Course;
import com.example.demo.entity.User;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CourseRepository courseRepository;

    public User createUser(User user) {
        if (user.getUserProfile() != null) {
            user.getUserProfile().setUser(user);
        }
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    @Transactional
    public User enrollCourse(Long studentId, Long courseId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("找不到 ID 為 " + studentId + " 的學生"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("找不到 ID 為 " + courseId + " 的課程"));

        student.getCourses().add(course);

        return userRepository.save(student);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
