package com.educational.platform.courses.course;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Lecture")
public class Lecture extends CurriculumItem {

	private String content;

	// for JPA
	private Lecture() {
		super();
	}

	public Lecture(String title, String description, String text, Integer serialNumber, Course course) {
		super(title, description, course, serialNumber);
		this.content = text;
	}
}

