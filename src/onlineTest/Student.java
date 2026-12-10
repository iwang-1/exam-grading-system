package onlineTest;

import java.io.Serializable;
import java.util.ArrayList;

public class Student implements Comparable<Object>, Serializable{
	private static final long serialVersionUID = 1L;

	private String name;

	private ArrayList<ArrayList<Answer>>answers=new ArrayList<ArrayList<Answer>>();

	private ArrayList<Integer>examID=new ArrayList<Integer>();
	
	public Student(String s) {
		name=s;
	}

	public void addAnswer(int id, int q, String[] a) {

		for(int i=0;i<examID.size();i++) {
			if(examID.get(i)==id) {
				answers.get(i).add(new Answer(q,a));
				return;
			}
		}

		examID.add(id);
		answers.add(new ArrayList<Answer>());
		answers.get(answers.size()-1).add(new Answer(q,a));
	}

	public void addAnswer(int id, int q, boolean a) {

		for(int i=0;i<examID.size();i++) {
			if(examID.get(i)==id) {
				answers.get(i).add(new Answer(q,a));
				return;
			}
		}

		examID.add(id);
		answers.add(new ArrayList<Answer>());
		answers.get(answers.size()-1).add(new Answer(q,a));
	}

	public String getName() {
		return name;
	}

	public ArrayList<Answer> getAnswers(int id){

		for(int i=0;i<examID.size();i++) {
			if(examID.get(i)==id) {

				return answers.get(i);
			}
		}
		return null;
	}

	public ArrayList<Integer> getExams(){
		return examID;
	}

	public int compareTo(Object o) {
		return this.getName().compareTo(((Student) o).getName());
	}

}
