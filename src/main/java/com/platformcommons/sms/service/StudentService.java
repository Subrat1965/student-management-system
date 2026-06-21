package com.platformcommons.sms.service;

import com.platformcommons.sms.dto.CourseResponse;
import com.platformcommons.sms.dto.StudentAdmissionRequest;
import com.platformcommons.sms.dto.StudentProfileUpdateRequest;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.entity.Student;
import com.platformcommons.sms.exception.BadRequestException;
import com.platformcommons.sms.exception.ResourceNotFoundException;
import com.platformcommons.sms.mapper.CourseMapper;
import com.platformcommons.sms.mapper.StudentMapper;
import com.platformcommons.sms.repository.CourseRepository;
import com.platformcommons.sms.repository.StudentRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;
    private final CourseMapper courseMapper;

    public StudentService(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            StudentMapper studentMapper,
            CourseMapper courseMapper
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentMapper = studentMapper;
        this.courseMapper = courseMapper;
    }

    public StudentResponse admitStudent(StudentAdmissionRequest request) {
        if (studentRepository.existsByStudentCode(request.getStudentCode())) {
            throw new BadRequestException("Student code already exists");
        }
        Student savedStudent = studentRepository.save(studentMapper.toEntity(request));
        return studentMapper.toResponse(savedStudent);
    }

    public List<StudentResponse> searchStudentsByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name).stream()
                .map(studentMapper::toResponse)
                .toList();
    }

    @Transactional
    public StudentResponse updateProfile(
            String studentCode,
            LocalDate dateOfBirth,
            StudentProfileUpdateRequest request
    ) {
        Student student = findValidatedStudent(studentCode, dateOfBirth);
        student.setEmail(request.getEmail());
        student.setMobileNumber(request.getMobileNumber());
        student.setFatherName(request.getFatherName());
        student.setMotherName(request.getMotherName());
        if (request.getAddresses() != null) {
            student.setAddresses(request.getAddresses().stream()
                    .map(studentMapper::toAddress)
                    .toList());
        }
        return studentMapper.toResponse(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getAssignedCourses(String studentCode, LocalDate dateOfBirth) {
        Student student = findValidatedStudent(studentCode, dateOfBirth);
        return student.getCourses().stream()
                .map(courseMapper::toResponse)
                .toList();
    }

    @Transactional
    public void leaveCourse(String studentCode, LocalDate dateOfBirth, Long courseId) {
        Student student = findValidatedStudent(studentCode, dateOfBirth);
        var course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        student.removeCourse(course);
        studentRepository.save(student);
    }

    private Student findValidatedStudent(String studentCode, LocalDate dateOfBirth) {
        return studentRepository.findByStudentCodeAndDateOfBirth(studentCode, dateOfBirth)
                .orElseThrow(() -> new BadRequestException("Invalid student_code or date_of_birth"));
    }
}
