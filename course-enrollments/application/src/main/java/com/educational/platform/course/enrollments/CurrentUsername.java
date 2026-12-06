package com.educational.platform.course.enrollments;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

/** Adapts the authenticated Spring Security principal to an enrollment username. */
public final class CurrentUsername {
    private CurrentUsername() {
    }

    public static String get() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return ((UserDetails) authentication.getPrincipal()).getUsername();
    }
}
