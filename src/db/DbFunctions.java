package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbFunctions {

    public Connection connectToDb() throws SQLException {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        Connection connection = DriverManager.getConnection(url, username, password);
        System.out.println("Connection established");

        return connection;
    }

    public void createTables(Connection connection) throws SQLException {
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
                        grade SMALLINT NOT NULL CHECK (grade BETWEEN 0 AND 100),
                        grade_date DATE DEFAULT CURRENT_DATE,
                        description  VARCHAR(80),
                        
                        FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
                        FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE
                    );
                    """;

            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate(createStudentsTable);
                statement.executeUpdate(createSubjectsTable);
                statement.executeUpdate(createGradesTable);
            }

            System.out.println("Database schema created successfully");
    }

    public void deleteTables(Connection connection) throws SQLException {
        String query = """
                DROP TABLE IF EXISTS grades;
                DROP TABLE IF EXISTS subjects;
                DROP TABLE IF EXISTS students;
                """;

        try (Statement statement = connection.createStatement()){
            statement.executeUpdate(query);
            System.out.println("Tables dropped");
        }
    }
}
