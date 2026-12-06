package com.educational.platform.courses.course;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

/** Read capability used by the course listing use case. */
public interface CourseListReader {

    @Query("SELECT new com.educational.platform.courses.course.CourseLightDTO(c.uuid, c.name, c.description, c.numberOfStudents) "
            + "FROM com.educational.platform.courses.course.Course c")
    List<CourseLightDTO> list();
}
