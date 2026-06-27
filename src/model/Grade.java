package model;
import java.sql.Date;

public class Grade {
    private Integer gradeId;
    private int grade;
    private String description;
    private Date gradeDate;

    private Integer studentId;
    private Integer subjectId;


    public Grade(Integer gradeId, Integer studentId, Integer subjectId, int grade, Date gradeDate, String description) {
        this.gradeId = gradeId;
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.grade = grade;
        this.gradeDate = gradeDate;
        this.description = description;
    }

    public Grade(Integer studentId, Integer subjectId, int grade, Date gradeDate, String description) {
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.grade = grade;
        this.gradeDate = gradeDate;
        this.description = description;
    }

    public Integer getGradeId() {
        return gradeId;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public Integer getSubjectId() {
        return subjectId;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public Date getGradeDate() {
        return gradeDate;
    }

    public void setGradeDate(Date gradeDate) {
        this.gradeDate = gradeDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
