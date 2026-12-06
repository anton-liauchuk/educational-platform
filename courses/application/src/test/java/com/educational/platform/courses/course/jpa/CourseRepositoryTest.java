package com.educational.platform.courses.course.jpa;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.educational.platform.courses.course.Course;
import com.educational.platform.courses.course.CourseDTOResultTransformer;
import com.educational.platform.courses.course.CourseRepository;
import com.educational.platform.courses.teacher.Teacher;
import com.educational.platform.courses.teacher.TeacherRepository;
import com.educational.platform.courses.teacher.create.CreateTeacherCommand;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(CourseDTOResultTransformer.class)
public class CourseRepositoryTest {

	private static final String TEACHER = "teacher";

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private TeacherRepository teacherRepository;

	@Test
	void queryDtoByUUID_validQuery_dtoRetrieved() {
		// given
		var createTeacherCommand = new CreateTeacherCommand(TEACHER);
		var teacher = new Teacher(createTeacherCommand);
		teacherRepository.save(teacher);

		var course = new Course("name", "description", teacher.getId(), null);
		courseRepository.save(course);

		// when
		var result = courseRepository.findDTOByUuid(course.toIdentity());

		// then
		assertThat(result).isNotEmpty();
		assertThat(result.get()).hasFieldOrPropertyWithValue("name", "name").hasFieldOrPropertyWithValue("description", "description");
	}

    @Test
    void list_projectsStudentCountWithoutExposingTheDomainValueObject() {
        var teacher = teacherRepository.save(new Teacher(new CreateTeacherCommand(TEACHER)));
        var course = new Course("Listed course", "Description", teacher.getId(), null);
        course.increaseNumberOfStudents();
        courseRepository.saveAndFlush(course);

        assertThat(courseRepository.list()).singleElement().satisfies(item -> {
            assertThat(item.uuid()).isEqualTo(course.toIdentity());
            assertThat(item.name()).isEqualTo("Listed course");
            assertThat(item.description()).isEqualTo("Description");
            assertThat(item.numberOfStudents()).isEqualTo(1);
        });
    }

}
