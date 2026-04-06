package model;

/**
 * Student class represents a student record in the system.
 * Encapsulates student data: registration number, name, age, and course.
 */
public class Student {
    private String regNo;
    private String name;
    private int age;
    private String course;

    // ─── Constructor ─────────────────────────────────────────────
    public Student(String regNo, String name, int age, String course) {
        this.regNo = regNo;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // ─── Getters ─────────────────────────────────────────────────
    public String getRegNo() {
        return regNo;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    // ─── Setters ─────────────────────────────────────────────────
    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // ─── Display ─────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("| %-12s | %-20s | %-5d | %-15s |", regNo, name, age, course);
    }

    /**
     * Returns a CSV-formatted string for file storage.
     */
    public String toFileString() {
        return regNo + "," + name + "," + age + "," + course;
    }

    /**
     * Creates a Student object from a CSV-formatted string.
     */
    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            return null;
        }
        return new Student(parts[0].trim(), parts[1].trim(),
                Integer.parseInt(parts[2].trim()), parts[3].trim());
    }
}
