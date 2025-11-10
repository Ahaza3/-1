package com.test;
import java.util.ArrayList;
import java.util.List;

public class Instructor {
    private String name;
    private String employeeId;
    private Department department; // 至少属于某个系
    private List<Subject> teachingSubjects; // 1..3 关系

    public Instructor(String name, String employeeId, Department department) {
        this.name = name;
        this.employeeId = employeeId;
        this.teachingSubjects = new ArrayList<>();
        setDepartment(department);
    }

    // 设置所属系部
    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.getInstructors().remove(this);
        }
        this.department = department;
        if (department != null && !department.getInstructors().contains(this)) {
            department.addInstructor(this);
        }
    }

    // 添加教学课程（1-3门）
    public boolean addTeachingSubject(Subject subject) {
        if (subject != null && !teachingSubjects.contains(subject) && teachingSubjects.size() < 3) {
            teachingSubjects.add(subject);
            subject.addInstructor(this);
            return true;
        }
        return false;
    }

    // 移除教学课程（确保至少1门）
    public boolean removeTeachingSubject(Subject subject) {
        if (teachingSubjects.size() > 1 && teachingSubjects.contains(subject)) {
            teachingSubjects.remove(subject);
            subject.removeInstructor(this);
            return true;
        }
        return false;
    }

    // Getter 方法
    public String getName() { return name; }
    public String getEmployeeId() { return employeeId; }
    public Department getDepartment() { return department; }
    public List<Subject> getTeachingSubjects() { return new ArrayList<>(teachingSubjects); }

    @Override
    public String toString() {
        return "Instructor{name='" + name + "', employeeId='" + employeeId +
                "', teachingSubjects=" + teachingSubjects.size() + "}";
    }
}
