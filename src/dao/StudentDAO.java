package dao;

import model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Student records.
 * Handles all CRUD operations and persists data to a CSV file.
 */
public class StudentDAO {
    private static final String DATA_FILE = "students.csv";
    private List<Student> students;

    public StudentDAO() {
        students = new ArrayList<>();
        loadFromFile();
    }

    // ─── CREATE ──────────────────────────────────────────────────
    /**
     * Adds a new student. Returns false if a student with the same
     * registration number already exists (prevents duplicates).
     */
    public boolean addStudent(Student student) {
        // Check for duplicate registration number
        for (Student s : students) {
            if (s.getRegNo().equalsIgnoreCase(student.getRegNo())) {
                return false; // Duplicate found
            }
        }
        students.add(student);
        saveToFile();
        return true;
    }

    // ─── READ ────────────────────────────────────────────────────
    /**
     * Returns a copy of all student records.
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Searches for a student by registration number.
     * Returns null if not found.
     */
    public Student searchByRegNo(String regNo) {
        for (Student s : students) {
            if (s.getRegNo().equalsIgnoreCase(regNo)) {
                return s;
            }
        }
        return null;
    }

    /**
     * Searches for students whose name contains the given keyword
     * (case-insensitive).
     */
    public List<Student> searchByName(String keyword) {
        List<Student> results = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(s);
            }
        }
        return results;
    }

    // ─── UPDATE ──────────────────────────────────────────────────
    /**
     * Updates an existing student record identified by registration number.
     * Returns true if the student was found and updated.
     */
    public boolean updateStudent(String regNo, String newName, int newAge, String newCourse) {
        for (Student s : students) {
            if (s.getRegNo().equalsIgnoreCase(regNo)) {
                s.setName(newName);
                s.setAge(newAge);
                s.setCourse(newCourse);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    // ─── DELETE ──────────────────────────────────────────────────
    /**
     * Deletes a student by registration number.
     * Returns true if found and deleted.
     */
    public boolean deleteStudent(String regNo) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRegNo().equalsIgnoreCase(regNo)) {
                students.remove(i);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    // ─── PERSISTENCE ─────────────────────────────────────────────
    /**
     * Saves the current list of students to the CSV file.
     */
    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [ERROR] Could not save data: " + e.getMessage());
        }
    }

    /**
     * Loads students from the CSV file into memory.
     */
    private void loadFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return; // First run – no data yet
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Student s = Student.fromFileString(line);
                    if (s != null) {
                        students.add(s);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("  [ERROR] Could not load data: " + e.getMessage());
        }
    }

    /**
     * Returns the total number of student records.
     */
    public int getCount() {
        return students.size();
    }
}
