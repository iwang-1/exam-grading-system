package onlineTest;
public interface Manager{
	
	public boolean addExam(int examId, String title);

	public void addTrueFalseQuestion(int examId, int questionNumber,
									    String text, double points, boolean answer);

	public void addMultipleChoiceQuestion(int examId, int questionNumber,
		    String text, double points, String[] answer);

	public void addFillInTheBlanksQuestion(int examId, int questionNumber,
		    String text, double points, String[] answer);

	public String getKey(int examId);

	public boolean addStudent(String name);

	public void answerTrueFalseQuestion(String studentName, int examId, int questionNumber, boolean answer);

	public void answerMultipleChoiceQuestion(String studentName, int examId, int questionNumber, String[] answer);

	public void answerFillInTheBlanksQuestion(String studentName, int examId, int questionNumber, String[] answer);

	public double getExamScore(String studentName, int examId);

	public String getGradingReport(String studentName, int examId);

	public void setLetterGradesCutoffs(String[] letterGrades, double[] cutoffs);

	public double getCourseNumericGrade(String studentName);

	public String getCourseLetterGrade(String studentName);

	public String getCourseGrades();

	public double getMaxScore(int examId);

	public double getMinScore(int examId);

	public double getAverageScore(int examId);

	public void saveManager(Manager manager, String fileName);

	public Manager restoreManager(String fileName);	
}
