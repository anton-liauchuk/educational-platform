package com.educational.platform.administration.course;

import com.educational.platform.common.exception.StateConflictException;

import java.util.UUID;

/**
 * Represents course proposal already declined exception.
 */
public class CourseProposalAlreadyDeclinedException extends StateConflictException {

    private final UUID uuid;

    public CourseProposalAlreadyDeclinedException(UUID uuid) {
        super();
        this.uuid = uuid;
    }

    @Override
    public String getMessage() {
        return "Course Proposal with uuid = " + uuid + " cannot be declined, course proposal was already declined";
    }

}
