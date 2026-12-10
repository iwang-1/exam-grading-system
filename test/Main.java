import onlineTest.*;
import java.io.File;

public class Main {
	static void check(boolean ok, String what) {
		if (!ok) throw new AssertionError(what);
	}

	static boolean near(double a, double b) {
		return Math.abs(a - b) < 1e-9;
	}

	public static void main(String[] args) {
		SystemManager m = new SystemManager();
		check(m.addExam(1, "Midterm") && !m.addExam(1, "Duplicate"), "exam ids are unique");
		m.addTrueFalseQuestion(1, 1, "The sky is blue", 4, true);
		m.addFillInTheBlanksQuestion(1, 2, "Name two vowels", 6, new String[] {"a", "e"});

		check(m.addStudent("ana") && m.addStudent("ben") && !m.addStudent(new String("ana")), "student names are unique");
		m.answerTrueFalseQuestion("ana", 1, 1, true);
		m.answerFillInTheBlanksQuestion("ana", 1, 2, new String[] {"a", "x"});
		m.answerTrueFalseQuestion("ben", 1, 1, true);
		m.answerFillInTheBlanksQuestion("ben", 1, 2, new String[] {"e", "a"});

		check(near(m.getExamScore("ana", 1), 7), "partial credit on blanks");
		check(near(m.getExamScore("ben", 1), 10), "full marks");
		check(m.getGradingReport("ana", 1).endsWith("Final Score: 7.0 out of 10.0"), "report: " + m.getGradingReport("ana", 1));
		check(near(m.getMaxScore(1), 10) && near(m.getMinScore(1), 7) && near(m.getAverageScore(1), 8.5), "class stats");

		m.setLetterGradesCutoffs(new String[] {"A", "B", "C", "F"}, new double[] {90, 80, 70, 0});
		check(m.getCourseLetterGrade("ana").equals("C") && m.getCourseLetterGrade("ben").equals("A"), "letter grades");
		check(m.getCourseGrades().startsWith("ana "), "course grades sorted by name");

		String file = "manager.tmp";
		m.saveManager(m, file);
		Manager back = m.restoreManager(file);
		new File(file).delete();
		check(near(back.getExamScore("ana", 1), 7), "state survives save and restore");
		System.out.println("exam system checks passed");
	}
}
