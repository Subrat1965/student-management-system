package com.platformcommons.sms.service;

import com.platformcommons.sms.dto.CourseRequest;
import com.platformcommons.sms.dto.CourseResponse;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.entity.Course;
import com.platformcommons.sms.exception.ResourceNotFoundException;
import com.platformcommons.sms.mapper.CourseMapper;
import com.platformcommons.sms.mapper.StudentMapper;
import com.platformcommons.sms.repository.CourseRepository;
import com.platformcommons.sms.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final CourseMapper courseMapper;
    private final StudentMapper studentMapper;

    public CourseService(
            CourseRepository courseRepository,
            StudentRepository studentRepository,
            CourseMapper courseMapper,
            StudentMapper studentMapper
    ) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.courseMapper = courseMapper;
        this.studentMapper = studentMapper;
    }

    public CourseResponse createCourse(CourseRequest request) {
        Course savedCourse = courseRepository.save(courseMapper.toEntity(request));
        return courseMapper.toResponse(savedCourse);
    }

    public List<CourseResponse> searchCoursesByName(String query) {
        return courseRepository.searchByCourseName(query).stream()
                .map(courseMapper::toResponse)
                .toList();
    }

    public List<CourseResponse> searchCoursesByTopic(String topic) {
        return courseRepository.searchByTopic(topic).stream()
                .map(courseMapper::toResponse)
                .toList();
    }

    public List<StudentResponse> getStudentsByCourse(Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException("Course not found");
        }
        return studentRepository.findStudentsByCourseId(courseId).stream()
                .map(studentMapper::toResponse)
                .toList();
    }

    @Transactional
    public void assignCourseToStudent(Long studentId, Long courseId) {
        var student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        var course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        student.addCourse(course);
        studentRepository.save(student);
    }
}
