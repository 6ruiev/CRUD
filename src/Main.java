import db.DbFunctions;
import model.Grade;
import model.Student;
import model.Subject;
import repository.GradeRepository;
import repository.StudentRepository;
import repository.SubjectRepository;
import validator.NameValidator;

import java.sql.Connection;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        DbFunctions db = new DbFunctions();

        try (Connection connection = db.connectToDb()) {

            StudentRepository studentRepository = new StudentRepository();
            SubjectRepository subjectRepository = new SubjectRepository();
            GradeRepository gradeRepository = new GradeRepository();

            while (true) {
                Scanner input = new Scanner(System.in);

                System.out.println("Choose: ");
                switch (input.nextLine()) {
                    case "1" -> addStudentUI(connection, studentRepository, input);
                    case "2" -> addSubjectUI(connection, subjectRepository, input);
                    case "3" -> gradeToStudentUI(connection, gradeRepository, studentRepository, subjectRepository, input);
                    case "4" -> showStudentsUI(connection, studentRepository, gradeRepository, input);
                    case "5" -> showSubjectsUI(connection, subjectRepository);
                }
            }
        } catch (Exception e) {
            System.out.println("Failed connection to DB");
        }
    }

    // - 1
    private static void addStudentUI(Connection connection, StudentRepository studentRepository, Scanner input) {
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
        }
    }

    // - 2
    private static void addSubjectUI(Connection connection, SubjectRepository subjectRepository, Scanner input) {
        while (true) {
            System.out.println("Input subject: ");
            String subject = input.nextLine();

            if (!NameValidator.SUBJECT.matches(subject)) {
                System.out.println("Wrong subject name. Only letters, length <= 25");
                continue;
            }

            subjectRepository.addSubject(connection, new Subject(subject));
        }
    }

    // - 3
    private static void gradeToStudentUI(Connection connection, GradeRepository gradeRepository, StudentRepository studentRepository, SubjectRepository subjectRepository, Scanner input) {
        while (true) {
            List<Student> students = studentRepository.getStudents(connection);
            List<Subject> subjects = subjectRepository.getSubjects(connection);

            if (students.isEmpty() || subjects.isEmpty()) {
                System.out.println("There's no students or subjects, first add them");
                return;
            }

            System.out.println("Choose student: ");
            printStudents(students);

            int studentId = input.nextInt();
            input.nextLine();
            boolean studentExists = students.stream()
                    .anyMatch(student -> Objects.equals(student.getStudentId(), studentId));

            if (!studentExists) {
                System.out.println("There's no student with such id");
                continue;
            }

            System.out.println("Choose subject: ");
            printSubjects(subjects);

            int subjectId = input.nextInt();
            input.nextLine();
            boolean subjectExists = subjects.stream()
                    .anyMatch(subject -> Objects.equals(subject.getSubjectId(), subjectId));

            if (!subjectExists) {
                System.out.println("There's no subject with such id");
                continue;
            }

            System.out.println("Input grade: ");
            int grade = input.nextInt();
            input.nextLine();

            if (grade > 100 || grade < 0) {
                System.out.println("Grade should be between 0 and 100");
                continue;
            }

            System.out.println("Input description: ");
            String description = input.nextLine();

            gradeRepository.addGrade(connection, new Grade(studentId, subjectId, grade, Date.valueOf(LocalDate.now()), description));

            return;
        }
    }

    // - 4
    private static void showStudentsUI(Connection connection, StudentRepository studentRepository, GradeRepository gradeRepository, Scanner input) {
        List<Student> students = studentRepository.getStudents(connection);

        if (students.isEmpty()) {
            System.out.println("There're no students");
            return;
        }

        while (true) {
            printStudents(students);

            System.out.println("Choose student: ");
            Integer studentId = input.nextInt();
            input.nextLine();

            boolean studentExists = students.stream()
                    .anyMatch(student -> Objects.equals(student.getStudentId(), studentId));

            if (!studentExists) {
                System.out.println("There's no such student");
                continue;
            }

           Map<Subject, ArrayList<Grade>> repository = gradeRepository.getStudentGrades(connection, students.get(studentId - 1));

            if (repository.isEmpty()) {
                return;
            }

            System.out.println(" ");
            for (Subject subject : repository.keySet()) {
                System.out.println(subject.getSubjectName() + ": ");

                ArrayList<Grade> grades = repository.get(subject);
                for (Grade grade : grades) {
                    System.out.print(grade.getGrade() + " | " + grade.getGradeDate() + " | " + grade.getDescription());
                    System.out.println(" ");
                }
                System.out.println(" ");
            }
        }

    }

    // - 5
    public static void showSubjectsUI(Connection connection, SubjectRepository subjectRepository) {
        List<Subject> subjects = subjectRepository.getSubjects(connection);

        if (subjects == null) {
            System.out.println("There're no subject at the moment");
            return;
        }

        for (Subject subject : subjects) {
            System.out.println(subject.getSubjectId() + ". " + subject.getSubjectName());
        }
        System.out.println(" ");
    }

    private static void printStudents(List<Student> students) {
        for (Student student : students) {
            System.out.println(student.getStudentId() + ". " + student.getStudentName() + " | " + student.getFaculty());
        }
    }

    private static void printSubjects(List<Subject> subjects) {
        for (Subject subject : subjects) {
            System.out.println(subject.getSubjectId() + ". " + subject.getSubjectName());
        }
    }

}