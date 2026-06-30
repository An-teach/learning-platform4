package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.entity.User;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TeacherService {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public TeacherService(UserRepository userRepository, CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public Course publishCourse(Long teacherId, Course course) {
        User teacher = userRepository.findById(teacherId)
                .filter(u -> u.getRole().contains("TEACHER"))
                .orElseThrow(() -> new RuntimeException("找不到該講師！"));
                
        course.setTeacher(teacher);
        return courseRepository.save(course);
    }

    public List<User> getCourseStudents(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("找不到該課程！"));
        return course.getStudents();
    }
    
    public List<Course> getCoursesByTeacherId(Long teacherId) {
        if (!userRepository.existsById(teacherId)) {
            throw new RuntimeException("找不到該講師！");
        }
        return courseRepository.findByTeacherId(teacherId);
    }
}