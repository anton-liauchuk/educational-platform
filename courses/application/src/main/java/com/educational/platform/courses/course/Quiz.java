package com.educational.platform.courses.course;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

@Entity
@DiscriminatorValue("Quiz")
public class Quiz extends CurriculumItem {

	@OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<Question> questions;

	// for JPA
	protected Quiz() {
		super();
	}

	public Quiz(String title, String description, List<String> questionContents, Integer serialNumber, Course course) {
		super(title, description, course, serialNumber);
		this.questions = questionContents.stream().map(content -> new Question(content, this)).collect(Collectors.toList());
	}
}

