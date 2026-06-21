package com.platformcommons.sms.mapper;

import com.platformcommons.sms.dto.CourseRequest;
import com.platformcommons.sms.dto.CourseResponse;
import com.platformcommons.sms.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public Course toEntity(CourseRequest request) {
        Course course = new Course();
        course.setCourseName(request.getCourseName());
        course.setDescription(request.getDescription());
        course.setCourseType(request.getCourseType());
        course.setDuration(request.getDuration());
        course.setTopics(request.getTopics());
        return course;
    }

    public CourseResponse toResponse(Course course) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setCourseName(course.getCourseName());
        response.setDescription(course.getDescription());
        response.setCourseType(course.getCourseType());
        response.setDuration(course.getDuration());
        response.setTopics(course.getTopics());
        return response;
    }
}
