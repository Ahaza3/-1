package com.test;

public class Building {
    private String name;
    private String location;

    public Building(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // Getter 和 Setter 方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Building{name='" + name + "', location='" + location + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Building building = (Building) obj;
        return name.equals(building.name) && location.equals(building.location);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + location.hashCode();
    }
}