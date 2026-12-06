package com.educational.platform.courses.course;

import com.educational.platform.courses.course.create.CreateCurriculumItemCommand;
import com.educational.platform.courses.course.create.CurriculumItemFactory;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class CurriculumItemFactoryTest {
    @Test
    void delegatesNewCommandTypesWithoutChangingTheFactory() {
        var expected = mock(CurriculumItem.class);
        var owner = mock(Course.class);
        var command = new CreateCurriculumItemCommand("title", "description", 1) {
            @Override
            public CurriculumItem createItem(Course course) {
                assertThat(course).isSameAs(owner);
                return expected;
            }
        };
        assertThat(CurriculumItemFactory.createFrom(command, owner)).isSameAs(expected);
    }
}
