package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbFunctions {

    public Connection connectToDb() {
        Connection connection = null;

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        try {
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established");
        } catch (SQLException e) {
            System.out.println("Connection failed");
            e.printStackTrace();
        }

        return connection;
    }

    public void createTables(Connection connection) {
        try (Statement statement = connection.createStatement()) {

            String createStudentsTable = """
                    CREATE TABLE IF NOT EXISTS students (
                        student_id SERIAL PRIMARY KEY,
                        name VARCHAR(50) NOT NULL,
                        faculty VARCHAR(50)
                    );
                    """;

            String createSubjectsTable = """
                    CREATE TABLE IF NOT EXISTS subjects (
                        subject_id SERIAL PRIMARY KEY,
                        subject_name VARCHAR(30) NOT NULL UNIQUE
                    );
                    """;

            String createGradesTable = """
                    CREATE TABLE IF NOT EXISTS grades (
                        grade_id SERIAL PRIMARY KEY,
                        student_id INT NOT NULL,
                        subject_id INT NOT NULL,
                        grade SMALLINT NOT NULL CHECK (grade >= 0 AND grade <= 100),
                        grade_date DATE DEFAULT CURRENT_DATE,
                        description  VARCHAR(80),
                        
                        FOREIGN KEY (student_id) REFERENCES students(student_id),
                        FOREIGN KEY (subject_id) REFERENCES subjects(subject_id)
                    );
                    """;

            statement.executeUpdate(createStudentsTable);
            System.out.println("Students table created");

            statement.executeUpdate(createSubjectsTable);
            System.out.println("Subjects table created");

            statement.executeUpdate(createGradesTable);
            System.out.println("Grades table created");

        } catch (Exception e) {
            System.out.println("Table creation failed");
            e.printStackTrace();
        }
    }

    public void deleteTables(Connection connection) {
        String query = """
                DROP TABLE IF EXISTS grades;
                DROP TABLE IF EXISTS subjects;
                DROP TABLE IF EXISTS students;
                """;

        try (Statement statement = connection.createStatement()){
            statement.executeUpdate(query);
            System.out.println("Tables dropped");
        } catch (Exception e) {
            System.out.println("Tables drop failed");
            e.printStackTrace();
        }
    }
}
