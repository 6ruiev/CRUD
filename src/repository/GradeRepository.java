package repository;
import model.Grade;
import model.Student;
import model.Subject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class GradeRepository {

    public Grade addGrade(Connection connection, Grade grade) {
        String query = """
                INSERT INTO grades (student_id, subject_id, grade, grade_date, description)
                VALUES (?, ?, ?, ?, ?)
                RETURNING grade_id;
                """;

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, grade.getStudentId());
            ps.setInt(2, grade.getSubjectId());
            ps.setInt(3, grade.getGrade());
            ps.setDate(4, grade.getGradeDate());
            ps.setString(5, grade.getDescription());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int dbId = rs.getInt("grade_id");
                    return new Grade(dbId, grade.getStudentId(), grade.getSubjectId(), grade.getGrade(), grade.getGradeDate(), grade.getDescription());
                }
            }

            System.out.println("Grade: " + grade.getGrade() + " added successfully");

        } catch (Exception e) {
            System.out.println("Error adding grade");
            e.printStackTrace();
        }

        return null;
    }

    public Map<Subject, ArrayList<Grade>> getStudentGrades(Connection connection, Student student) {
        Map<Subject, ArrayList<Grade>> result = new LinkedHashMap<>();

        if (student == null) {
            System.out.println("There's no such student");
            return null;
        }

        String query = """
                SELECT
                    g.grade_id,
                    g.student_id,
                    g.subject_id,
                    g.grade,
                    g.grade_date,
                    g.description,
                
                    s.subject_id AS s_id,
                    s.subject_name AS s_name
                FROM grades g
                JOIN subjects s ON g.subject_id = s.subject_id
                WHERE g.student_id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, student.getStudentId());

            boolean found = false;

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    found = true;
                    Subject subject = new Subject(rs.getInt("s_id"), rs.getString("s_name"));
                    Grade grade = new Grade(
                            rs.getInt("grade_id"), rs.getInt("student_id"),
                            rs.getInt("subject_id"), rs.getInt("grade"),
                            rs.getDate("grade_date"), rs.getString("description")
                    );
                    result.computeIfAbsent(subject, key -> new ArrayList<>()).add(grade);
                }
            }

            if (!found) {
                System.out.println("This student has no grades yet");
                System.out.println(" ");
            }

        } catch (SQLException e) {
            System.out.println("Error with getting student grades");
            e.printStackTrace();
        }

        return result;
    }

    public void updateGrade(Connection connection, Grade grade, Grade newGrade) {
        String query = """
                UPDATE grades
                SET grade = ?, grade_date = ?, description = ?
                WHERE grade_id = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, newGrade.getGrade());
            ps.setDate(2, newGrade.getGradeDate());
            ps.setString(3, newGrade.getDescription());
            ps.setInt(4, grade.getGradeId());

            int updatedRows = ps.executeUpdate();

            if (updatedRows == 0) {
                System.out.println("There's no grade with such id");
            }
        } catch (SQLException e) {
            System.out.println("Error changing grade");
            e.printStackTrace();
        }
    }
}
