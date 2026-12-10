package onlineTest;

import java.io.Serializable;
import java.util.ArrayList;

public class Exam implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private ArrayList<Question> questions;

	private double total;
	
	public Exam(int examId, String t) {
		id=examId;
		total=0;
		questions=new ArrayList<Question>();
	}

	public void addQuestion(Question q) {
		questions.add(q);
		total+=q.getPoints();
	}

	public int getID() {
		return id;
	}

	public ArrayList<Question> getQuestions(){
		return questions;
	}

	public double getTotalScore() {
		return total;
	}
}
