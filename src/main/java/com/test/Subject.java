package com.test;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private String name;
    private String code;
    private Department department; // 属于某个系
    private List<Instructor> instructors; // 被1..*教师教授
    private List<Student> enrolledStudents; // 被0..*学生选修

    public Subject(String name, String code, Department department) {
        this.name = name;
        this.code = code;
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        setDepartment(department);
    }

    // 设置所属系部
    public void setDepartment(Department department) {
        this.department = department;
        if (department != null && !department.getSubjects().contains(this)) {
            department.addSubject(this);
        }
    }

    // 添加指导教师
    public void addInstructor(Instructor instructor) {
        if (instructor != null && !instructors.contains(instructor)) {
            instructors.add(instructor);
            if (!instructor.getTeachingSubjects().contains(this)) {
                instructor.addTeachingSubject(this);
            }
        }
    }

    // 移除指导教师
    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
    }

    // 学生选课
    public boolean enrollStudent(Student student) {
        if (student != null && !enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            if (!student.getEnrolledSubjects().contains(this)) {
                student.enrollInSubject(this);
            }
            return true;
        }
        return false;
    }

    // 学生退课
    public boolean unenrollStudent(Student student) {
        if (enrolledStudents.contains(student)) {
            enrolledStudents.remove(student);
            student.unenrollFromSubject(this);
            return true;
        }
        return false;
    }

    // Getter 方法
    public String getName() { return name; }
    public String getCode() { return code; }
    public Department getDepartment() { return department; }
    public List<Instructor> getInstructors() { return new ArrayList<>(instructors); }
    public List<Student> getEnrolledStudents() { return new ArrayList<>(enrolledStudents); }

    @Override
    public String toString() {
        return "Subject{name='" + name + "', code='" + code +
                "', instructors=" + instructors.size() +
                ", students=" + enrolledStudents.size() + "}";
    }
}
