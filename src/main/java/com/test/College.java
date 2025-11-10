package com.test;

import java.util.ArrayList;
import java.util.List;

public class College {
    private String name;
    private List<Building> buildings; // 聚合关系 - 建筑构成学院
    private List<Course> courses;     // 组合关系 - 课程是学院的一部分

    public College(String name) {
        this.name = name;
        this.buildings = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    // 聚合关系方法：添加建筑（建筑可以独立存在）
    public void addBuilding(Building building) {
        if (building != null && !buildings.contains(building)) {
            this.buildings.add(building);
        }
    }

    // 组合关系方法：创建课程（课程依赖于学院存在）
    public Course createCourse(String courseName, String courseCode, Building building) {
        // 约束：课程必须在某个建筑中进行
        if (building == null) {
            throw new IllegalArgumentException("Course must be held in a building");
        }

        // 确保建筑属于这个学院
        if (!buildings.contains(building)) {
            throw new IllegalArgumentException("Building must belong to the college");
        }

        Course course = new Course(courseName, courseCode, building);
        this.courses.add(course);
        return course;
    }

    // 移除课程（组合关系，课程随学院销毁）
    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    // Getter 和 Setter 方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Building> getBuildings() {
        return new ArrayList<>(buildings); // 返回副本以保护封装
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses); // 返回副本以保护封装
    }

    @Override
    public String toString() {
        return "College{name='" + name + "', buildings=" + buildings.size() + ", courses=" + courses.size() + "}";
    }
}