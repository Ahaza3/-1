package com.test;
import java.util.ArrayList;
import java.util.List;

public class School {
    private String name;
    private List<Department> departments; // 1..* 关系
    private List<Student> students;       // 0..* 关系

    public School(String name) {
        this.name = name;
        this.departments = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    // 添加系部
    public void addDepartment(Department department) {
        if (department != null && !departments.contains(department)) {
            departments.add(department);
        }
    }

    // 注册学生
    public void enrollStudent(Student student) {
        if (student != null && !students.contains(student)) {
            students.add(student);
        }
    }

    // Getter 方法
    public String getName() { return name; }
    public List<Department> getDepartments() { return new ArrayList<>(departments); }
    public List<Student> getStudents() { return new ArrayList<>(students); }

    @Override
    public String toString() {
        return "School{name='" + name + "', departments=" + departments.size() +
                ", students=" + students.size() + "}";
    }
}