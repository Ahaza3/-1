package com.test;

public class Course {
    private String courseName;
    private String courseCode;
    private Building building; // 约束：课程必须在某个建筑中进行

    public Course(String courseName, String courseCode, Building building) {
        // 强制约束：课程必须有建筑
        if (building == null) {
            throw new IllegalArgumentException("Course must be held in a building");
        }

        this.courseName = courseName;
        this.courseCode = courseCode;
        this.building = building;
    }

    // Getter 和 Setter 方法
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public Building getBuilding() {
        return building;
    }

    // 设置建筑时也要遵守约束
    public void setBuilding(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Course must be held in a building");
        }
        this.building = building;
    }

    @Override
    public String toString() {
        return "Course{courseName='" + courseName + "', courseCode='" + courseCode +
                "', building=" + building.getName() + "}";
    }
}
