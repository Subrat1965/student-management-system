package com.platformcommons.sms.repository;

import com.platformcommons.sms.entity.Student;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByStudentCode(String studentCode);

    Optional<Student> findByStudentCodeAndDateOfBirth(String studentCode, LocalDate dateOfBirth);

    List<Student> findByNameContainingIgnoreCase(String name);

    @Query("select s from Student s join s.courses c where c.id = :courseId")
    List<Student> findStudentsByCourseId(@Param("courseId") Long courseId);
}
