package com.mgm.onetomany.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Answers {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int aId;
	private String answer;
	@ManyToOne()
	private Questions question;
	public int getaId() {
		return aId;
	}
	public void setaId(int aId) {
		this.aId = aId;
	}
	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	public Questions getQuestion() {
		return question;
	}
	public void setQuestion(Questions question) {
		this.question = question;
	}
	public Answers(String answer, Questions question) {
		super();
		this.answer = answer;
		this.question = question;
	}
	public Answers(int aId, String answer, Questions question) {
		super();
		this.aId = aId;
		this.answer = answer;
		this.question = question;
	}
	public Answers() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Answers [aId=" + aId + ", answer=" + answer + "]";
	}
	
}
