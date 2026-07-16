package repository;
import model.Subject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class SubjectRepository {

    public Subject addSubject(Connection connection, Subject subject) {
        String query = """
                INSERT INTO subjects (subject_name)
                VALUES (?)
                ON CONFLICT (subject_name) 
                DO UPDATE SET subject_name = EXCLUDED.subject_name
                RETURNING subject_id;
                """;

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, subject.getSubjectName());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int dbId = rs.getInt("subject_id");
                    return new Subject(dbId, subject.getSubjectName());
                }
            }
            System.out.println("Subject: " + subject.getSubjectName() + " added successfully");

        } catch (Exception e) {
            System.out.println("Error adding subject to db");
            e.printStackTrace();
        }

        return null;
    }

    public List<Subject> getSubjects(Connection connection) {
        String query = """
                SELECT subject_id, subject_name
                FROM subjects
                """;

        List<Subject> subjects = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            try (ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    int dbId = rs.getInt("subject_id");
                    String subjectName = rs.getString("subject_name");
                    subjects.add(new Subject(dbId, subjectName));
                }
            }
        } catch (Exception e) {
            System.out.println("Error getting subjects list");
            e.printStackTrace();
        }

        return subjects;
    }

}
