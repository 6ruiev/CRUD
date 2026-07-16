package ui;

import model.Grade;
import model.Student;
import model.Subject;
import repository.GradeRepository;
import repository.StudentRepository;
import repository.SubjectRepository;

import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GradeUI {

    private final Connection connection;
    private final Scanner input;
    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final StudentUI studentUI;
    private final SubjectUI subjectUI;

    public GradeUI(Connection connection, Scanner input, GradeRepository gradeRepository, StudentRepository studentRepository,
                   SubjectRepository subjectRepository, StudentUI studentUI, SubjectUI subjectUI) {
        this.connection = connection;
        this.input = input;
        this.gradeRepository = gradeRepository;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
        this.studentUI = studentUI;
        this.subjectUI = subjectUI;
    }

    public void gradeToStudentUI() {
        while (true) {
            List<Student> students = studentRepository.getStudents(connection);
            List<Subject> subjects = subjectRepository.getSubjects(connection);

            if (students.isEmpty() || subjects.isEmpty()) {
                System.out.println("There's no students or subjects, first add them");
                return;
            }

            Student selectedStudent = studentUI.chooseStudent(students);

            if (selectedStudent == null) {
                continue;
            }

            Subject selectedSubject = subjectUI.chooseSubject(subjects);

            if (selectedSubject == null) {
                continue;
            }

            int grade = InputHelper.readInt(input, "Input grade: ");

            if (!isValidGrade(grade)) {
                System.out.println(" ");
                System.out.println("Grade should be between 0 and 100 and not null");
                continue;
            }

            System.out.println(" ");
            System.out.print("Input description: ");
            String description = input.nextLine();

            gradeRepository.addGrade(connection, new Grade(selectedStudent.getStudentId(), selectedSubject.getSubjectId(), grade, Date.valueOf(LocalDate.now()), description));

            return;
        }
    }

    public void updateGradeUI() {
        List<Student> students = studentRepository.getStudents(connection);

        if (students.isEmpty()) {
            System.out.println("There're no students yet");
            return;
        }

        while (true) {

            Student selectedStudent = studentUI.chooseStudent(students);

            if (selectedStudent == null) {
                continue;
            }

            Map<Subject, ArrayList<Grade>> subjectGrades = gradeRepository.getStudentGrades(connection, selectedStudent);

            if (subjectGrades.isEmpty()) {
                continue;
            }

            List<Subject> subjects = new ArrayList<>(subjectGrades.keySet());

            Subject selectedSubject = chooseStudentSubject(subjects);

            if (selectedSubject == null) {
                continue;
            }

            List<Grade> grades = subjectGrades.get(selectedSubject);

            Grade selectedGrade = chooseGrade(grades);

            if (selectedGrade == null) {
                continue;
            }

            System.out.println(" ");
            Integer grade = InputHelper.readInt(input, "Input new grade: ");

            if (!isValidGrade(grade)) {
                System.out.println(" ");
                System.out.println("Grade should be between 0 and 100");
                System.out.println(" ");
                continue;
            }

            System.out.println(" ");
            System.out.print("Input description: ");
            String description = input.nextLine();

            Grade newGrade = new Grade(selectedStudent.getStudentId(), selectedSubject.getSubjectId(), grade, Date.valueOf(LocalDate.now()), description);

            gradeRepository.updateGrade(connection, selectedGrade, newGrade);
            return;
        }

    }

    private Grade chooseGrade(List<Grade> grades) {
        System.out.println(" ");

        for (int i = 0; i < grades.size(); i++) {
            Grade grade = grades.get(i);

            System.out.println((i + 1) + ") " + grade.getGrade() + " | " +  grade.getGradeDate() + " | " + grade.getDescription());
        }

        System.out.println(" ");
        Integer gradeNumber = InputHelper.readInt(input, "Choose grade: ");

        if (gradeNumber < 1 || gradeNumber > grades.size()) {
            System.out.println(" ");
            System.out.println("There's no such grade");
            return null;
        }

        return grades.get(gradeNumber - 1);
    }

    private Subject chooseStudentSubject(List<Subject> subjects) {
        System.out.println(" ");

        for (int i = 0; i < subjects.size(); i++) {
            Subject subject = subjects.get(i);
            System.out.println((i + 1) + ") " + subject.getSubjectName());
        }

        System.out.println(" ");
        Integer subjectNumber = InputHelper.readInt(input, "Choose subject: ");

        if (subjectNumber < 1 || subjectNumber > subjects.size()) {
            System.out.println(" ");
            System.out.println("There's no such subject");
            return null;
        }

        return subjects.get(subjectNumber - 1);
    }

    private boolean isValidGrade(int grade) {
        return grade >= 0 && grade <= 100;
    }
}
