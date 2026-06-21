package com.platformcommons.sms.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.platformcommons.sms.dto.StudentAdmissionRequest;
import com.platformcommons.sms.dto.StudentResponse;
import com.platformcommons.sms.entity.Gender;
import com.platformcommons.sms.entity.Student;
import com.platformcommons.sms.exception.BadRequestException;
import com.platformcommons.sms.mapper.CourseMapper;
import com.platformcommons.sms.mapper.StudentMapper;
import com.platformcommons.sms.repository.CourseRepository;
import com.platformcommons.sms.repository.StudentRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        StudentMapper studentMapper = new StudentMapper();
        CourseMapper courseMapper = new CourseMapper();
        studentService = new StudentService(studentRepository, courseRepository, studentMapper, courseMapper);
    }

    @Test
    void admitStudentCreatesStudentWhenCodeIsUnique() {
        StudentAdmissionRequest request = admissionRequest();
        Student savedStudent = new Student();
        savedStudent.setId(1L);
        savedStudent.setName(request.getName());
        savedStudent.setDateOfBirth(request.getDateOfBirth());
        savedStudent.setGender(request.getGender());
        savedStudent.setStudentCode(request.getStudentCode());

        when(studentRepository.existsByStudentCode("STU001")).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(savedStudent);

        StudentResponse response = studentService.admitStudent(request);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getStudentCode()).isEqualTo("STU001");
        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void admitStudentRejectsDuplicateStudentCode() {
        StudentAdmissionRequest request = admissionRequest();
        when(studentRepository.existsByStudentCode("STU001")).thenReturn(true);

        assertThatThrownBy(() -> studentService.admitStudent(request))
                .isInstanceOf(BadRequestException.class)
                .hasMessage("Student code already exists");

        verify(studentRepository, never()).save(any(Student.class));
    }

    private StudentAdmissionRequest admissionRequest() {
        StudentAdmissionRequest request = new StudentAdmissionRequest();
        request.setName("Asha Verma");
        request.setDateOfBirth(LocalDate.of(2002, 5, 10));
        request.setGender(Gender.FEMALE);
        request.setStudentCode("STU001");
        return request;
    }
}
