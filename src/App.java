import dao.StudentDAO;
import model.Student;
import util.InputValidator;

import java.util.List;
import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║           STUDENT MANAGEMENT SYSTEM (Java)                  ║
 * ║                                                              ║
 * ║   A console-based CRUD application for managing student     ║
 * ║   records with file-based persistence.                      ║
 * ║                                                              ║
 * ║   Features:                                                  ║
 * ║     • Add, View, Search, Update, Delete students            ║
 * ║     • Input validation & duplicate prevention               ║
 * ║     • CSV file storage                                       ║
 * ╚══════════════════════════════════════════════════════════════╝
 *
 * @author Student
 * @version 1.0
 */
public class App {

    private static final StudentDAO studentDAO = new StudentDAO();
    private static final Scanner scanner = new Scanner(System.in);

    // ─── ANSI color codes for a polished console UI ──────────────
    private static final String RESET   = "\u001B[0m";
    private static final String BOLD    = "\u001B[1m";
    private static final String CYAN    = "\u001B[36m";
    private static final String GREEN   = "\u001B[32m";
    private static final String YELLOW  = "\u001B[33m";
    private static final String RED     = "\u001B[31m";
    private static final String BLUE    = "\u001B[34m";
    private static final String MAGENTA = "\u001B[35m";

    // ═══════════════════════════════════════════════════════════════
    //  MAIN METHOD
    // ═══════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        printWelcomeBanner();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputValidator.readInt(scanner,
                    CYAN + "  ➤ Enter your choice: " + RESET, 0, 6);

            switch (choice) {
                case 1: addStudent();       break;
                case 2: viewAllStudents();  break;
                case 3: searchStudent();    break;
                case 4: updateStudent();    break;
                case 5: deleteStudent();    break;
                case 6: viewStatistics();   break;
                case 0:
                    running = false;
                    printExitBanner();
                    break;
            }
        }
        scanner.close();
    }

    // ═══════════════════════════════════════════════════════════════
    //  MENU DISPLAY
    // ═══════════════════════════════════════════════════════════════
    private static void printMenu() {
        System.out.println();
        System.out.println(CYAN + "  ╔════════════════════════════════════════╗" + RESET);
        System.out.println(CYAN + "  ║" + BOLD + "         📋  MAIN MENU                 " + RESET + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ╠════════════════════════════════════════╣" + RESET);
        System.out.println(CYAN + "  ║" + RESET + "   [1]  ➕  Add Student                " + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ║" + RESET + "   [2]  📄  View All Students          " + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ║" + RESET + "   [3]  🔍  Search Student             " + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ║" + RESET + "   [4]  ✏️   Update Student             " + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ║" + RESET + "   [5]  🗑️   Delete Student             " + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ║" + RESET + "   [6]  📊  Statistics                 " + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ║" + RESET + "   [0]  🚪  Exit                       " + CYAN + "║" + RESET);
        System.out.println(CYAN + "  ╚════════════════════════════════════════╝" + RESET);
    }

    // ═══════════════════════════════════════════════════════════════
    //  1. ADD STUDENT
    // ═══════════════════════════════════════════════════════════════
    private static void addStudent() {
        printSectionHeader("ADD NEW STUDENT");

        String regNo  = InputValidator.readRegNo(scanner,  "  Reg No (e.g. REG001): ");
        String name   = InputValidator.readString(scanner, "  Full Name           : ");
        int    age    = InputValidator.readInt(scanner,     "  Age (5-100)         : ", 5, 100);
        String course = InputValidator.readString(scanner, "  Course              : ");

        Student student = new Student(regNo, name, age, course);

        if (studentDAO.addStudent(student)) {
            System.out.println(GREEN + "\n  ✅  Student added successfully!" + RESET);
            printStudentCard(student);
        } else {
            System.out.println(RED + "\n  ❌  A student with Reg No '"
                    + regNo + "' already exists!" + RESET);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  2. VIEW ALL STUDENTS
    // ═══════════════════════════════════════════════════════════════
    private static void viewAllStudents() {
        printSectionHeader("ALL STUDENT RECORDS");

        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println(YELLOW + "  ⚠  No student records found." + RESET);
            return;
        }

        printTableHeader();
        for (Student s : students) {
            System.out.println("  " + s.toString());
        }
        printTableFooter();
        System.out.println(BLUE + "  Total records: " + students.size() + RESET);
    }

    // ═══════════════════════════════════════════════════════════════
    //  3. SEARCH STUDENT
    // ═══════════════════════════════════════════════════════════════
    private static void searchStudent() {
        printSectionHeader("SEARCH STUDENT");

        System.out.println("  [1] Search by Registration Number");
        System.out.println("  [2] Search by Name");
        int option = InputValidator.readInt(scanner, "  ➤ Choose search type: ", 1, 2);

        if (option == 1) {
            String regNo = InputValidator.readRegNo(scanner, "  Enter Reg No: ");
            Student student = studentDAO.searchByRegNo(regNo);
            if (student != null) {
                System.out.println(GREEN + "\n  ✅  Student found!" + RESET);
                printStudentCard(student);
            } else {
                System.out.println(RED + "  ❌  No student found with Reg No: "
                        + regNo + RESET);
            }
        } else {
            String keyword = InputValidator.readString(scanner, "  Enter name to search: ");
            List<Student> results = studentDAO.searchByName(keyword);
            if (results.isEmpty()) {
                System.out.println(RED + "  ❌  No students found matching '"
                        + keyword + "'" + RESET);
            } else {
                System.out.println(GREEN + "\n  ✅  Found "
                        + results.size() + " result(s):" + RESET);
                printTableHeader();
                for (Student s : results) {
                    System.out.println("  " + s.toString());
                }
                printTableFooter();
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  4. UPDATE STUDENT
    // ═══════════════════════════════════════════════════════════════
    private static void updateStudent() {
        printSectionHeader("UPDATE STUDENT");

        String regNo = InputValidator.readRegNo(scanner, "  Enter Reg No to update: ");
        Student existing = studentDAO.searchByRegNo(regNo);

        if (existing == null) {
            System.out.println(RED + "  ❌  No student found with Reg No: "
                    + regNo + RESET);
            return;
        }

        System.out.println(YELLOW + "\n  Current record:" + RESET);
        printStudentCard(existing);

        System.out.println(YELLOW + "\n  Enter new details (leave blank to keep current):" + RESET);

        System.out.print("  New Name [" + existing.getName() + "]: ");
        String newName = scanner.nextLine().trim();
        if (newName.isEmpty()) newName = existing.getName();

        System.out.print("  New Age [" + existing.getAge() + "]: ");
        String ageStr = scanner.nextLine().trim();
        int newAge = existing.getAge();
        if (!ageStr.isEmpty()) {
            try {
                newAge = Integer.parseInt(ageStr);
                if (newAge < 5 || newAge > 100) {
                    System.out.println(YELLOW + "  [!] Invalid age. Keeping current value." + RESET);
                    newAge = existing.getAge();
                }
            } catch (NumberFormatException e) {
                System.out.println(YELLOW + "  [!] Invalid input. Keeping current value." + RESET);
            }
        }

        System.out.print("  New Course [" + existing.getCourse() + "]: ");
        String newCourse = scanner.nextLine().trim();
        if (newCourse.isEmpty()) newCourse = existing.getCourse();

        if (InputValidator.confirmAction(scanner, "\n  Confirm update?")) {
            if (studentDAO.updateStudent(regNo, newName, newAge, newCourse)) {
                System.out.println(GREEN + "  ✅  Student updated successfully!" + RESET);
                printStudentCard(studentDAO.searchByRegNo(regNo));
            }
        } else {
            System.out.println(YELLOW + "  ⚠  Update cancelled." + RESET);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  5. DELETE STUDENT
    // ═══════════════════════════════════════════════════════════════
    private static void deleteStudent() {
        printSectionHeader("DELETE STUDENT");

        String regNo = InputValidator.readRegNo(scanner, "  Enter Reg No to delete: ");
        Student existing = studentDAO.searchByRegNo(regNo);

        if (existing == null) {
            System.out.println(RED + "  ❌  No student found with Reg No: "
                    + regNo + RESET);
            return;
        }

        System.out.println(YELLOW + "\n  Record to delete:" + RESET);
        printStudentCard(existing);

        if (InputValidator.confirmAction(scanner,
                RED + "\n  ⚠  This action cannot be undone. Proceed?" + RESET)) {
            if (studentDAO.deleteStudent(regNo)) {
                System.out.println(GREEN + "  ✅  Student record deleted successfully!" + RESET);
            }
        } else {
            System.out.println(YELLOW + "  ⚠  Deletion cancelled." + RESET);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  6. STATISTICS
    // ═══════════════════════════════════════════════════════════════
    private static void viewStatistics() {
        printSectionHeader("STATISTICS");

        List<Student> students = studentDAO.getAllStudents();
        int total = students.size();

        System.out.println("  📊  Total Students : " + BOLD + total + RESET);

        if (total > 0) {
            int totalAge = 0;
            int youngest = Integer.MAX_VALUE;
            int oldest   = Integer.MIN_VALUE;

            for (Student s : students) {
                totalAge += s.getAge();
                if (s.getAge() < youngest) youngest = s.getAge();
                if (s.getAge() > oldest)   oldest   = s.getAge();
            }

            double avgAge = (double) totalAge / total;
            System.out.printf("  📈  Average Age    : %.1f%n", avgAge);
            System.out.println("  👶  Youngest       : " + youngest);
            System.out.println("  👴  Oldest         : " + oldest);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  UI HELPER METHODS
    // ═══════════════════════════════════════════════════════════════
    private static void printWelcomeBanner() {
        System.out.println();
        System.out.println(CYAN + BOLD);
        System.out.println("  ╔══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                          ║");
        System.out.println("  ║        🎓  STUDENT MANAGEMENT SYSTEM  🎓                ║");
        System.out.println("  ║                                                          ║");
        System.out.println("  ║        Version 1.0  |  Java Console Application         ║");
        System.out.println("  ║        Software Engineering Practical Work               ║");
        System.out.println("  ║                                                          ║");
        System.out.println("  ╚══════════════════════════════════════════════════════════╝");
        System.out.println(RESET);
        System.out.println(BLUE + "  Records loaded: " + studentDAO.getCount() + RESET);
    }

    private static void printExitBanner() {
        System.out.println();
        System.out.println(MAGENTA + BOLD);
        System.out.println("  ╔══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                          ║");
        System.out.println("  ║        👋  Thank you for using the system!               ║");
        System.out.println("  ║            Goodbye!                                      ║");
        System.out.println("  ║                                                          ║");
        System.out.println("  ╚══════════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }

    private static void printSectionHeader(String title) {
        System.out.println();
        System.out.println(BLUE + BOLD + "  ┌──────────────────────────────────────────┐" + RESET);
        System.out.printf(BLUE + BOLD + "  │  %-40s│%n" + RESET, title);
        System.out.println(BLUE + BOLD + "  └──────────────────────────────────────────┘" + RESET);
    }

    private static void printStudentCard(Student s) {
        System.out.println(CYAN + "  ┌────────────────────────────────────┐" + RESET);
        System.out.println(CYAN + "  │" + RESET + "  Reg No  : " + BOLD + s.getRegNo() + RESET
                + padRight("", 22 - s.getRegNo().length()) + CYAN + "│" + RESET);
        System.out.println(CYAN + "  │" + RESET + "  Name    : " + s.getName()
                + padRight("", 22 - s.getName().length()) + CYAN + "│" + RESET);
        System.out.println(CYAN + "  │" + RESET + "  Age     : " + s.getAge()
                + padRight("", 22 - String.valueOf(s.getAge()).length()) + CYAN + "│" + RESET);
        System.out.println(CYAN + "  │" + RESET + "  Course  : " + s.getCourse()
                + padRight("", 22 - s.getCourse().length()) + CYAN + "│" + RESET);
        System.out.println(CYAN + "  └────────────────────────────────────┘" + RESET);
    }

    private static void printTableHeader() {
        System.out.println("  +--------------+----------------------+-------+-----------------+");
        System.out.println("  | " + BOLD + "Reg No" + RESET + "       | " + BOLD + "Name" + RESET
                + "                 | " + BOLD + "Age" + RESET + "   | " + BOLD + "Course" + RESET + "          |");
        System.out.println("  +--------------+----------------------+-------+-----------------+");
    }

    private static void printTableFooter() {
        System.out.println("  +--------------+----------------------+-------+-----------------+");
    }

    private static String padRight(String s, int n) {
        if (n <= 0) return "";
        return String.format("%-" + n + "s", s);
    }
}
