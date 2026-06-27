package model;

import java.util.Objects;

public class Subject {
    private Integer subjectId;
    private String subjectName;

    public Subject(Integer subjectId, String subjectName) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
    }

    public Subject(String subjectName) {
        this.subjectName = subjectName;
    }

    public Integer getSubjectId() {
        return subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) { return false; }
        if (this == o) { return true; }

        if (!(o instanceof Subject subject)) {
            return false;
        }

        return this.getSubjectId() == subject.getSubjectId();
    }

    @Override
    public int hashCode() {
        return Objects.hash(subjectId);
    }
}

