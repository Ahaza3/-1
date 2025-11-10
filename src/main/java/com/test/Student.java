package com.test;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private String studentId;
    private School school;
    private List<Subject> enrolledSubjects; // 1..5 关系

    public Student(String name, String studentId, School school) {
        this.name = name;
        this.studentId = studentId;
        this.enrolledSubjects = new ArrayList<>();
        setSchool(school);
    }

    // 设置所属学校
    public void setSchool(School school) {
        this.school = school;
        if (school != null && !school.getStudents().contains(this)) {
            school.enrollStudent(this);
        }
    }

    // 选课（1-5门）
    public boolean enrollInSubject(Subject subject) {
        if (subject != null && !enrolledSubjects.contains(subject) && enrolledSubjects.size() < 5) {
            enrolledSubjects.add(subject);
            if (!subject.getEnrolledStudents().contains(this)) {
                subject.enrollStudent(this);
            }
            return true;
        }
        return false;
    }

    // 退课（确保至少1门）
    public boolean unenrollFromSubject(Subject subject) {
        if (enrolledSubjects.size() > 1 && enrolledSubjects.contains(subject)) {
            enrolledSubjects.remove(subject);
            subject.unenrollStudent(this);
            return true;
        }
        return false;
    }

    // Getter 方法
    public String getName() { return name; }
    public String getStudentId() { return studentId; }
    public School getSchool() { return school; }
    public List<Subject> getEnrolledSubjects() { return new ArrayList<>(enrolledSubjects); }

    @Override
    public String toString() {
        return "Student{name='" + name + "', studentId='" + studentId +
                "', enrolledSubjects=" + enrolledSubjects.size() + "}";
    }
}
