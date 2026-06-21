package com.platformcommons.sms.repository;

import com.platformcommons.sms.entity.Course;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("select c from Course c where lower(c.courseName) like lower(concat('%', :query, '%'))")
    List<Course> searchByCourseName(@Param("query") String query);

    @Query("select distinct c from Course c join c.topics t where lower(t) like lower(concat('%', :topic, '%'))")
    List<Course> searchByTopic(@Param("topic") String topic);
}
