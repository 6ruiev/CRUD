package ui;

import model.Subject;
import repository.SubjectRepository;
import validator.NameValidator;

import java.sql.Connection;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class SubjectUI {

    private final Connection connection;
    private final Scanner input;
    private final SubjectRepository subjectRepository;

    public SubjectUI(Connection connection, Scanner input, SubjectRepository subjectRepository) {
        this.connection = connection;
        this.input = input;
        this.subjectRepository = subjectRepository;
    }

    public void addSubjectUI() {
        while (true) {
            System.out.println("Input subject: ");
            String subject = input.nextLine();

            if (!NameValidator.SUBJECT.matches(subject)) {
                System.out.println("Wrong subject name. Only letters, length <= 25");
                continue;
            }

            subjectRepository.addSubject(connection, new Subject(subject));
            return;
        }
    }

    public void showSubjectsUI() {
        List<Subject> subjects = subjectRepository.getSubjects(connection);

        if (subjects.isEmpty()) {
            System.out.println("There're no subject at the moment");
            return;
        }

        printSubjects(subjects);
        System.out.println(" ");
    }

    private void printSubjects(List<Subject> subjects) {
        System.out.println(" ");
        for (Subject subject : subjects) {
            System.out.println(subject.getSubjectId() + ". " + subject.getSubjectName());
        }
    }

    public Subject chooseSubject(List<Subject> subjects) {
        System.out.println(" ");
        printSubjects(subjects);
        System.out.println(" ");

        int subjectId =  InputHelper.readInt(input, "Choose subject: ");

        Subject selectedSubject = subjects.stream()
                .filter(subject -> Objects.equals(subject.getSubjectId(), subjectId))
                .findFirst()
                .orElse(null);

        if (selectedSubject == null) {
            System.out.println("There's no such subject");
        }

        return selectedSubject;
    }


}
