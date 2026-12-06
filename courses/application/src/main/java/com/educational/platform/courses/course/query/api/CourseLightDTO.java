package com.educational.platform.courses.course.query.api;

import java.util.UUID;

/** Framework-independent course listing projection. */
public record CourseLightDTO(UUID uuid, String name, String description, int numberOfStudents) {
}
