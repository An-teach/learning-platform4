package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Course;
import com.example.demo.entity.User;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UserRepository;

@Service
public class StudentService {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public StudentService(UserRepository userRepository, CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public String enrollInCourse(Long studentId, Long courseId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("找不到該學生！"));

        if (!student.isPaid()) {
            throw new RuntimeException("您尚未完成學費繳納審核，無法進行選課！");
        }

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("找不到該課程！"));

        if (student.getCourses().contains(course)) {
            throw new RuntimeException("您已選修過這門課程！");
        }

        student.getCourses().add(course);
        userRepository.save(student);

        return "選課成功！已成功選修課程: " + course.getTitle();
    }
    
    public List<Course> getStudentCourses(Long studentId) {
        User student = userRepository.findById(studentId)
                .filter(u -> u.getRole().contains("STUDENT"))
                .orElseThrow(() -> new RuntimeException("找不到該學生！"));
                
        return student.getCourses(); 
    }
}