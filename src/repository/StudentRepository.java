package repository;
import model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class StudentRepository {

    public Student addStudent(Connection connection, Student student) {
        String query = """
                INSERT INTO students (name, faculty)
                VALUES (?, ?)
                RETURNING student_id;
                """;

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getFaculty());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int dbId = rs.getInt("student_id");
                    return new Student(dbId, student.getStudentName(), student.getFaculty());
                }
            }

            System.out.println("Student: " + student.getStudentName() + " " + student.getFaculty() + " added successfully");

        } catch (Exception e) {
            System.out.println("Error adding student to db");
            e.printStackTrace();
        }

        return null;
    }

    public List<Student> getStudents(Connection connection) {
        String query = """
                SELECT student_id, name, faculty
                FROM students
                """;

        List<Student> students = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            try (ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    int dbId = rs.getInt("student_id");
                    String name = rs.getString("name");
                    String faculty = rs.getString("faculty");
                    students.add(new Student(dbId, name, faculty));
                }
            }

        } catch (Exception e) {
            System.out.println("Error getting students list");
            e.printStackTrace();
        }

        return students;
    }
}
