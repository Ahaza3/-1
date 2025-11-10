package com.test;

import java.util.ArrayList;
import java.util.List;

public class
Department {
    private String name;
    private School school;
    private List<Instructor> instructors; // 1..* 关系
    private List<Subject> subjects;       // 1..* 关系

    public Department(String name, School school) {
        this.name = name;
        this.school = school;
        this.instructors = new ArrayList<>();
        this.subjects = new ArrayList<>();
        school.addDepartment(this);
    }

    // 添加指导教师（至少1位）
    public void addInstructor(Instructor instructor) {
        if (instructor != null && !instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.setDepartment(this);
        }
    }

    // 添加课程（至少1门）
    public void addSubject(Subject subject) {
        if (subject != null && !subjects.contains(subject)) {
            subjects.add(subject);
            subject.setDepartment(this);
        }
    }

    // 移除指导教师（确保至少保留1位）
    public boolean removeInstructor(Instructor instructor) {
        if (instructors.size() > 1 && instructors.contains(instructor)) {
            instructors.remove(instructor);
            instructor.setDepartment(null);
            return true;
        }
        return false; // 不能移除最后一位教师
    }

    // Getter 方法
    public String getName() { return name; }
    public School getSchool() { return school; }
    public List<Instructor> getInstructors() { return new ArrayList<>(instructors); }
    public List<Subject> getSubjects() { return new ArrayList<>(subjects); }

    @Override
    public String toString() {
        return "Department{name='" + name + "', instructors=" + instructors.size() +
                ", subjects=" + subjects.size() + "}";
    }
}
