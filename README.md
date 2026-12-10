# exam-grading-system

An exam manager in Java: exams with true/false, multiple-choice and fill-in-the-blank questions, students, scoring, grade reports and course letter grades.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

Fill-in-the-blank answers earn partial credit by fraction correct. The manager reports per-exam max, min and average, produces a per-question grading report, maps the course average to a letter grade through configurable cutoffs, and can be saved to and restored from a file with Java serialization. `test/Main.java` walks one exam through two students and checks scores, reports, grades and save/restore.
