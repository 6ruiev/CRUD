package ui;

import model.Grade;
import model.Student;
import model.Subject;
import repository.GradeRepository;
import repository.StudentRepository;
import validator.NameValidator;

import java.sql.Connection;
import java.util.*;

public class StudentUI {

    private final Connection connection;
    private final Scanner input;
    private final StudentRepository studentRepository;
    private final GradeRepository gradeRepository;

    public StudentUI(Connection connection, Scanner input, StudentRepository studentRepository, GradeRepository gradeRepository) {
        this.connection = connection;
        this.input = input;
        this.studentRepository = studentRepository;
        this.gradeRepository = gradeRepository;
    }

    public void addStudent() {
        while (true) {
            System.out.println("Input name: ");
            String name = input.nextLine();

            if (!NameValidator.NAME.matches(name)) {
                System.out.println("Wrong name input. Format: Name Surname");
                continue;
            }

            System.out.println("Input faculty: ");
            String faculty = input.nextLine();

            if (!NameValidator.FACULTY.matches(faculty)) {
                System.out.println("Wrong faculty input. Only letters, length <= 30");
                continue;
            }

            studentRepository.addStudent(connection, new Student(name, faculty));
            System.out.println("Student: " + name + " | " + faculty + " successfully added");
            return;
        }
    }

    public void showStudents() {
        List<Student> students = studentRepository.getStudents(connection);

        if (students.isEmpty()) {
            System.out.println("There're no students");
            return;
        }

        while (true) {
            Student selectedStudent = chooseStudent(students);

            if (selectedStudent == null) {
                continue;
            }

            Map<Subject, ArrayList<Grade>> subjectGrades = gradeRepository.getStudentGrades(connection, selectedStudent);

            if (subjectGrades.isEmpty()) {
                return;
            }

            printSubjectGrades(subjectGrades);
            return;
        }
    }

    public Student chooseStudent(List<Student> students) {
        System.out.println(" ");
        printStudents(students);
        System.out.println(" ");

        Integer studentId = InputHelper.readInt(input, "Choose Student: ");

        Student selectedStudent = students.stream()
                .filter(student -> Objects.equals(student.getStudentId(), studentId))
                .findFirst()
                .orElse(null);

        if (selectedStudent == null) {
            System.out.println("There's no such student");
        }

        return selectedStudent;
    }

    private void printSubjectGrades(Map<Subject, ArrayList<Grade>> subjectGrades) {
        System.out.println(" ");
        for (Subject subject : subjectGrades.keySet()) {
            System.out.println(subject.getSubjectName() + ": ");

            ArrayList<Grade> grades = subjectGrades.get(subject);
            for (Grade grade : grades) {
                System.out.print(grade.getGrade() + " | " + grade.getGradeDate() + " | " + grade.getDescription());
                System.out.println(" ");
            }
            System.out.println(" ");
        }
    }

    private void printStudents(List<Student> students) {
        for (Student student : students) {
            System.out.println(student.getStudentId() + ". " + student.getStudentName() + " | " + student.getFaculty());
        }
    }

}
