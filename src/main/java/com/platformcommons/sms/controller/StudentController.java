package com.platformcommons.sms.controller;

import com.platformcommons.sms.dto.CourseResponse;
import com.platformcommons.sms.dto.StudentProfileUpdateRequest;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.service.CourseService;
import com.platformcommons.sms.service.StudentService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @PutMapping("/{studentCode}/profile")
    public ResponseEntity<StudentResponse> updateProfile(
            @PathVariable String studentCode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth,
            @Valid @RequestBody StudentProfileUpdateRequest request
    ) {
        return ResponseEntity.ok(studentService.updateProfile(studentCode, dateOfBirth, request));
    }

    @GetMapping("/{studentCode}/courses")
    public ResponseEntity<List<CourseResponse>> getAssignedCourses(
            @PathVariable String studentCode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth
    ) {
        return ResponseEntity.ok(studentService.getAssignedCourses(studentCode, dateOfBirth));
    }

    @GetMapping("/courses/search/by-name")
    public ResponseEntity<List<CourseResponse>> searchCoursesByName(@RequestParam String query) {
        return ResponseEntity.ok(courseService.searchCoursesByName(query));
    }

    @GetMapping("/courses/search/by-topic")
    public ResponseEntity<List<CourseResponse>> searchCoursesByTopic(@RequestParam String topic) {
        return ResponseEntity.ok(courseService.searchCoursesByTopic(topic));
    }

    @DeleteMapping("/{studentCode}/courses/{courseId}")
    public ResponseEntity<Map<String, String>> leaveCourse(
            @PathVariable String studentCode,
            @PathVariable Long courseId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateOfBirth
    ) {
        studentService.leaveCourse(studentCode, dateOfBirth, courseId);
        return ResponseEntity.ok(Map.of("message", "Course removed from student"));
    }
}
