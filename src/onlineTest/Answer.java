package onlineTest;

import java.io.Serializable;
import java.util.Arrays;

public class Answer implements Serializable{

	private static final long serialVersionUID = 1L;
	private int questionNumber;

	private boolean tfanswer;

	private String[] answer;

	public Answer(int q, boolean a) {
		questionNumber=q;
		tfanswer=a;
	}

	public Answer(int q, String[] a) {
		questionNumber=q;
		
		Arrays.sort(a);
		answer=a;
	}

	public int getQuestionNumber() {
		return questionNumber;
	}

	public String getAnswer() {
		if(answer==null) {
			if(tfanswer) {
				return "True";
			}
			return "False";
		}
		return Arrays.toString(answer);
	}

	public String[] getArrayAnswer() {
		return answer;
	}
}
