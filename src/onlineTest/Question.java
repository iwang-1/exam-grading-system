package onlineTest;

import java.io.Serializable;
import java.util.Arrays;

public class Question implements Serializable{

	private static final long serialVersionUID = 1L;

	private int questionNumber;

	private String text;

	private double points;

	private boolean tfAnswer;

	private String[] answer;

	private boolean isMC=false;

	public Question(int number, String q, double p, boolean a) {
		questionNumber=number;
		text=q;
		points=p;
		tfAnswer=a;
		
	}

	public Question(int number, String q, double p, String[] a,boolean t) {
		questionNumber=number;
		text=q;
		points=p;
		isMC=t;
		Arrays.sort(a);
		answer=a;
	}

	public boolean getisMC() {
		return isMC;
	}

	public int getquestionNumber() {
		return questionNumber;
	}

	public String toString() {
		String toReturn="Question Text: "+text+"\nPoints: "+points+"\nCorrect Answer: ";
		return toReturn+getAnswer();

	}

	public String getAnswer() {
		if(answer==null) {
			if(tfAnswer) {
				return "True";
			}
			return "False";
		}
		return Arrays.toString(answer);
	}

	public double getPoints() {
		return points;
	}

	public String[] getArrayAnswer() {
		return answer;
	}
}
