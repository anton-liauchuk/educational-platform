package com.educational.platform.course.enrollments;

import org.springframework.stereotype.Component;

import com.educational.platform.course.enrollments.student.Student;
import com.educational.platform.course.enrollments.student.StudentRepository;

/**
 * Represents the logic for retrieving the student entity from database for current authenticated user.
 */
@Component
public class CurrentUserAsStudent {

    private final StudentRepository studentRepository;

    public CurrentUserAsStudent(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Represents current user as student.
     *
     * @return teacher.
     */
    public Student userAsStudent() {
        var username = CurrentUsername.get();

        return studentRepository.findByUsername(username);
    }

}
