package com.platformcommons.sms.controller;

import com.platformcommons.sms.dto.CourseRequest;
import com.platformcommons.sms.dto.CourseResponse;
import com.platformcommons.sms.dto.StudentAdmissionRequest;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.service.CourseService;
import com.platformcommons.sms.service.StudentService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final StudentService studentService;
    private final CourseService courseService;

    public AdminController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @PostMapping("/students")
    public ResponseEntity<StudentResponse> admitStudent(@Valid @RequestBody StudentAdmissionRequest request) {
        StudentResponse response = studentService.admitStudent(request);
        return ResponseEntity.created(URI.create("/api/admin/students/" + response.getId())).body(response);
    }

    @PostMapping("/courses")
    public ResponseEntity<CourseResponse> createCourse(@Valid @RequestBody CourseRequest request) {
        CourseResponse response = courseService.createCourse(request);
        return ResponseEntity.created(URI.create("/api/admin/courses/" + response.getId())).body(response);
    }

    @PostMapping("/students/{studentId}/courses/{courseId}")
    public ResponseEntity<Map<String, String>> assignCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId
    ) {
        courseService.assignCourseToStudent(studentId, courseId);
        return ResponseEntity.ok(Map.of("message", "Course assigned to student"));
    }

    @GetMapping("/students/search")
    public ResponseEntity<List<StudentResponse>> searchStudentsByName(@RequestParam String name) {
        return ResponseEntity.ok(studentService.searchStudentsByName(name));
    }

    @GetMapping("/courses/{courseId}/students")
    public ResponseEntity<List<StudentResponse>> getStudentsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.getStudentsByCourse(courseId));
    }
}
