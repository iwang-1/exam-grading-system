package onlineTest;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class SystemManager implements Manager, Serializable {

	private static final long serialVersionUID = 1L;

	private ArrayList<Exam> exams=new ArrayList<Exam>();

	private ArrayList<Student> students=new ArrayList<Student>();
	private String[] letter;
	private double[] percent;

	private Exam examFind(int id) {
		for(Exam val:exams) {
			if(val.getID()==id) {
				return val;
			}
		}
		return null;
	}

	private void addQuestion(int examId, int questionNumber, String text, double points, String[] answer,boolean isMC) {

		Exam temp=examFind(examId);

		for(Question question:temp.getQuestions()) {
			if(question.getquestionNumber()==questionNumber) {
				question=new Question(questionNumber,text,points,answer,isMC);
				return;
			}
		}

		temp.addQuestion(new Question(questionNumber,text,points,answer,isMC));
	}

	public boolean addExam(int examId, String title) {

		for(Exam val:exams) {
			if(val.getID()==examId) {
				return false;
			}
		}
		exams.add(new Exam(examId,title));
		return true;
	}

	public void addTrueFalseQuestion(int examId, int questionNumber, String text, double points, boolean answer) {

		Exam temp=examFind(examId);

		for(Question question:temp.getQuestions()) {
			if(question.getquestionNumber()==questionNumber) {
				question=new Question(questionNumber,text,points,answer);
				return;
			}
		}
		temp.addQuestion(new Question(questionNumber,text,points,answer));
		
	}

	public void addMultipleChoiceQuestion(int examId, int questionNumber, String text, double points, String[] answer) {
		addQuestion(examId,questionNumber,text,points,answer,true);
		
	}

	public void addFillInTheBlanksQuestion(int examId, int questionNumber, String text, double points, String[] answer) {
		addQuestion(examId,questionNumber,text,points,answer,false);
	}

	public String getKey(int examId) {
		String toReturn="";

		for(Question question:examFind(examId).getQuestions()) {
			toReturn+=question+"\n";
		}
		return toReturn;
	}

	public boolean addStudent(String name) {
		for(Student val:students) {

			if(val.getName().equals(name)) {
				return false;
			}
		}
		students.add(new Student(name));
		return true;
	}

	private Student studentFind(String s) {
		for(Student val:students) {
			if(val.getName().equals(s)) {
				return val;
			}
		}
		return null;
	}

	public void answerTrueFalseQuestion(String studentName, int examId, int questionNumber, boolean answer) {
		studentFind(studentName).addAnswer(examId, questionNumber, answer);
		
	}

	public void answerMultipleChoiceQuestion(String studentName, int examId, int questionNumber, String[] answer) {
		studentFind(studentName).addAnswer(examId, questionNumber, answer);

	}

	public void answerFillInTheBlanksQuestion(String studentName, int examId, int questionNumber, String[] answer) {
		studentFind(studentName).addAnswer(examId, questionNumber, answer);
		
	}

	public double getExamScore(String studentName, int examId) {
		double correct=0;

		ArrayList<Answer> curAnswer=studentFind(studentName).getAnswers(examId);

		ArrayList<Question> curQuestion=examFind(examId).getQuestions();

		for(int i=0;i<curAnswer.size();i++) {

			String[]answerArray=curAnswer.get(i).getArrayAnswer();

			if(answerArray!=null&&!curQuestion.get(i).getisMC()) {
				double correctAnswer=0;

				for(String answer:curAnswer.get(i).getArrayAnswer()) {
					for(String question:curQuestion.get(i).getArrayAnswer()) {
						if(answer.equals(question)) {
							correctAnswer++;
							break;
						}
					}
				}

				correct+=correctAnswer/curQuestion.get(i).getArrayAnswer().length*curQuestion.get(i).getPoints();

			}
			else {

				if(curAnswer.get(i).getAnswer().equals(curQuestion.get(i).getAnswer())) {
					correct+=curQuestion.get(i).getPoints();

				}

			}
		}
		return correct;

	}

	public String getGradingReport(String studentName, int examId) {
		String toReturn="";
		double correct=0;

		Exam curExam=examFind(examId);

		ArrayList<Answer> curAnswer=studentFind(studentName).getAnswers(examId);

		ArrayList<Question> curQuestion=curExam.getQuestions();

		for(int i=0;i<curAnswer.size();i++) {
			toReturn+="Question #"+curQuestion.get(i).getquestionNumber()+" ";

			String[]answerArray=curAnswer.get(i).getArrayAnswer();

			if(answerArray!=null&&!curQuestion.get(i).getisMC()) {
				double correctAnswer=0;

				for(String answer:curAnswer.get(i).getArrayAnswer()) {
					for(String question:curQuestion.get(i).getArrayAnswer()) {
						if(answer.equals(question)) {
							correctAnswer++;
							break;
						}
					}
				}

				double points=correctAnswer/curQuestion.get(i).getArrayAnswer().length*curQuestion.get(i).getPoints();
				correct+=points;
				toReturn+=points;
			}

			else {
				if(curAnswer.get(i).getAnswer().equals(curQuestion.get(i).getAnswer())) {
					correct+=curQuestion.get(i).getPoints();
					toReturn+=curQuestion.get(i).getPoints();
				}
				else {
					toReturn+="0.0";
				}
			}
			
			toReturn+=" points out of "+curQuestion.get(i).getPoints()+"\n";
		}
		toReturn+="Final Score: "+correct+" out of "+curExam.getTotalScore();
		
		return toReturn;
		
	}

	public void setLetterGradesCutoffs(String[] letterGrades, double[] cutoffs) {
		letter=letterGrades;
		percent=cutoffs;
		
	}

	public double getCourseNumericGrade(String studentName) {
		Student cur=studentFind(studentName);
		double grade=0;

		for(int i:cur.getExams()) {
			grade+=getExamScore(studentName,i)/examFind(i).getTotalScore();
		}
		return grade/cur.getExams().size()*100;
		
	}

	public String getCourseLetterGrade(String studentName) {
		
		double score=getCourseNumericGrade(studentName);

		for(int i=0;i<letter.length;i++) {
			if(percent[i]<=score) {
				return letter[i];
			}
			
		}
		return letter[letter.length-1];
	}

	public String getCourseGrades() {
		String toReturn="";

		Collections.sort(students);
		for(Student s:students) {
			
			toReturn+=s.getName()+" "+getCourseNumericGrade(s.getName())+" "+getCourseLetterGrade(s.getName());
			toReturn+="\n";
		}
		return toReturn;
		
	}

	public double getMaxScore(int examId) {
		double max=0;

		for(Student s:students) {
			double curScore=getExamScore(s.getName(),examId);
			if(max<curScore) {
				max=curScore;
			}	
		}
		return max;

	}

	public double getMinScore(int examId) {
		double min=100;

		for(Student s:students) {
			double curScore=getExamScore(s.getName(),examId);
			if(min>curScore) {
				min=curScore;
			}	
		}
		return min;
	}

	public double getAverageScore(int examId) {
		double avg=0;

		for(Student s:students) {
			avg+=getExamScore(s.getName(),examId);
		}
		return avg/students.size();
	}

	public void saveManager(Manager manager, String fileName) {
		try {
			File file = new File(fileName);

			ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file));

			output.writeObject((SystemManager)manager);
			output.close();
		}catch(IOException e) {
			
		}

	}

	public Manager restoreManager(String fileName) {
		try {
			File file = new File(fileName);

			if (!file.exists()) {
				return new SystemManager();
			} 
			else {

				ObjectInputStream input = new ObjectInputStream(new FileInputStream(file));
				SystemManager cur = (SystemManager) input.readObject();
				input.close();
				return cur;
			}
		}catch(IOException | ClassNotFoundException e) {
		}
		return null;
	}

}
