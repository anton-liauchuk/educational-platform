package com.educational.platform.courses.course;

import com.educational.platform.courses.course.create.CreateCurriculumItemCommand;

/**
 * Represents Curriculum Item Factory.
 */
public class CurriculumItemFactory {

    public static CurriculumItem createFrom(CreateCurriculumItemCommand command, Course course) {
        return command == null ? null : command.createItem(course);
    }
}
