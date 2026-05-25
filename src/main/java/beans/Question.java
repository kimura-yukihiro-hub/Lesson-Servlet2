package beans;

import java.io.Serializable;

public class Question implements Serializable {
	private int id;
	private String questionText;
	
	public Question() {}
	
	public int getId() {return id; }
	public void setId(int id) {this.id = id; }
	
	public String getQuestionText() { return questionText; }
	public void setQuestionText(String questionText) { this.questionText = questionText; }

}
