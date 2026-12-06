package com.educational.platform.courses.course.query.api;

import java.util.List;

/** Read capability used by the course listing use case. */
public interface CourseListReader {
    List<CourseLightDTO> list();
}
