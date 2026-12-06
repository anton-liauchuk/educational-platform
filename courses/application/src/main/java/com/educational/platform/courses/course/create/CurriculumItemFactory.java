package com.educational.platform.courses.course.create;

import com.educational.platform.courses.course.Course;
import com.educational.platform.courses.course.CurriculumItem;

/**
 * Represents Curriculum Item Factory.
 */
public class CurriculumItemFactory {

    public static CurriculumItem createFrom(CreateCurriculumItemCommand command, Course course) {
        return command == null ? null : command.createItem(course);
    }
}
