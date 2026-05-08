package com.hardy.ocpfy.model;

import java.util.List;

public class Question {

	private int id;
    private String text;
    private List<String> options;
    private List<String> correctAnswers;
    private String explanation;
    
	public Question(int id, String text, List<String> options, List<String> correctAnswers, String explanation) {
		this.id = id;
		this.text = text;
		this.options = options;
		this.correctAnswers = correctAnswers;
		this.explanation = explanation;
	}

	
	
	public Question() {
	}


	public String getExplanation() {
		return explanation;
	}

	public int getId() {
		return id;
	}
	
	public String getText() {
		return text;
	}

	public List<String> getOptions() {
		return options;
	}

	public List<String> getCorrectAnswers() {
		return correctAnswers;
	}
    
}
