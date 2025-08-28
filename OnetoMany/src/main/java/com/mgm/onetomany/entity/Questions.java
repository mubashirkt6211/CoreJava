package com.mgm.onetomany.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Questions {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int qId;
	private String question;
	@OneToMany(mappedBy = "question")
	List<Answers>  answer;
	public int getqId() {
		return qId;
	}
	public void setqId(int qId) {
		this.qId = qId;
	}
	public String getQuestion() {
		return question;
	}
	public void setQuestion(String question) {
		this.question = question;
	}
	public List<Answers> getAnswer() {
		return answer;
	}
	public void setAnswer(List<Answers> answer) {
		this.answer = answer;
	}
	public Questions(String question, List<Answers> answer) {
		super();
		this.question = question;
		this.answer = answer;
	}
	public Questions(int qId, String question, List<Answers> answer) {
		super();
		this.qId = qId;
		this.question = question;
		this.answer = answer;
	}
	public Questions() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Questions [qId=" + qId + ", question=" + question + ", answer=" + answer + "]";
	}
	
}
