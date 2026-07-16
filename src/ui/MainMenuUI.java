package ui;

import repository.GradeRepository;
import repository.StudentRepository;
import repository.SubjectRepository;

import java.sql.Connection;
import java.util.Scanner;

public class MainMenuUI {

    private final Connection connection;
    private final Scanner input;

    private final StudentUI studentUI;
    private final SubjectUI subjectUI;
    private final GradeUI gradeUI;

    public MainMenuUI(Connection connection, Scanner input, StudentRepository studentRepository, SubjectRepository subjectRepository, GradeRepository gradeRepository) {
        this.connection = connection;
        this.input = input;
        this.studentUI = new StudentUI(connection, input, studentRepository, gradeRepository);
        this.subjectUI = new SubjectUI(connection, input, subjectRepository);
        this.gradeUI = new GradeUI(connection, input, gradeRepository, studentRepository, subjectRepository, studentUI, subjectUI);
    }

    public void start() {
        while (true) {
            System.out.println(" ");
            System.out.println("1. Add student");
            System.out.println("2. Add subject");
            System.out.println("3. Grade student");
            System.out.println("4. Show students info");
            System.out.println("5. Show subjects");
            System.out.println("6. Update student grade");
            System.out.println("0. Exit");
            //System.out.println("7. Delete student");
            //System.out.println("8. Delete subject");

            System.out.print("Choose: ");
            switch (input.nextLine()) {
                case "1" -> studentUI.addStudent();
                case "2" -> subjectUI.addSubjectUI();
                case "3" -> gradeUI.gradeToStudentUI();
                case "4" -> studentUI.showStudents();
                case "5" -> subjectUI.showSubjectsUI();
                case "6" -> gradeUI.updateGradeUI();
                case "0" -> {
                    System.out.println("Cao");
                    return;
                }
                default -> System.out.println("Wrong option");
            }
            System.out.println(" ");
        }
    }
}