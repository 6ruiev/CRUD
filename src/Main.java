import db.DbFunctions;
import repository.GradeRepository;
import repository.StudentRepository;
import repository.SubjectRepository;
import ui.MainMenuUI;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        DbFunctions db = new DbFunctions();

        try (Connection connection = db.connectToDb()) {

            db.createTables(connection);
            Scanner input = new Scanner(System.in);

            StudentRepository studentRepository = new StudentRepository();
            SubjectRepository subjectRepository = new SubjectRepository();
            GradeRepository gradeRepository = new GradeRepository();

            MainMenuUI mainMenuUI = new MainMenuUI(connection, input, studentRepository, subjectRepository, gradeRepository);

            mainMenuUI.start();

        } catch (SQLException e) {
            System.out.println("Failed connection to DB");
            e.printStackTrace();
        }
    }
}