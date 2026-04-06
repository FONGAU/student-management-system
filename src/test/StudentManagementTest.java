package test;

import dao.StudentDAO;
import model.Student;

import java.util.List;

/**
 * Test class for verifying CRUD operations in the Student Management System.
 * Runs automated test cases and prints results to the console.
 *
 * Test Cases:
 *   TC-01: Add a new student            → Student saved
 *   TC-02: Prevent duplicate Reg No     → Duplicate rejected
 *   TC-03: View all students            → List returned
 *   TC-04: Search by valid Reg No       → Student details found
 *   TC-05: Search by invalid Reg No     → Not found
 *   TC-06: Search by name keyword       → Matching results
 *   TC-07: Update existing student      → Record updated
 *   TC-08: Delete existing student      → Record removed
 *   TC-09: Delete non-existent student  → Not found
 */
public class StudentManagementTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("\n══════════════════════════════════════════════");
        System.out.println("    STUDENT MANAGEMENT SYSTEM – TEST SUITE    ");
        System.out.println("══════════════════════════════════════════════\n");

        StudentDAO dao = new StudentDAO();

        // ─── TC-01: Add Student ──────────────────────────────────
        Student s1 = new Student("REG001", "Alice Johnson", 20, "Computer Science");
        boolean added = dao.addStudent(s1);
        assertTest("TC-01: Add new student", added, true);

        // ─── TC-02: Prevent Duplicate ────────────────────────────
        Student duplicate = new Student("REG001", "Bob Smith", 22, "Mathematics");
        boolean dupAdded = dao.addStudent(duplicate);
        assertTest("TC-02: Reject duplicate Reg No", dupAdded, false);

        // Add more students for further tests
        dao.addStudent(new Student("REG002", "Bob Smith", 22, "Mathematics"));
        dao.addStudent(new Student("REG003", "Charlie Brown", 19, "Physics"));

        // ─── TC-03: View All Students ────────────────────────────
        List<Student> allStudents = dao.getAllStudents();
        assertTest("TC-03: View all students (count >= 3)", allStudents.size() >= 3, true);

        // ─── TC-04: Search by Valid Reg No ───────────────────────
        Student found = dao.searchByRegNo("REG001");
        assertTest("TC-04: Search by valid Reg No", found != null, true);
        if (found != null) {
            assertTest("TC-04b: Verify name matches", found.getName().equals("Alice Johnson"), true);
        }

        // ─── TC-05: Search by Invalid Reg No ────────────────────
        Student notFound = dao.searchByRegNo("REG999");
        assertTest("TC-05: Search by invalid Reg No", notFound == null, true);

        // ─── TC-06: Search by Name ───────────────────────────────
        List<Student> nameResults = dao.searchByName("bob");
        assertTest("TC-06: Search by name keyword 'bob'", nameResults.size() >= 1, true);

        // ─── TC-07: Update Student ───────────────────────────────
        boolean updated = dao.updateStudent("REG002", "Robert Smith", 23, "Applied Math");
        assertTest("TC-07: Update existing student", updated, true);
        Student updatedStudent = dao.searchByRegNo("REG002");
        if (updatedStudent != null) {
            assertTest("TC-07b: Verify updated name", updatedStudent.getName().equals("Robert Smith"), true);
            assertTest("TC-07c: Verify updated age", updatedStudent.getAge() == 23, true);
        }

        // ─── TC-08: Delete Existing Student ──────────────────────
        boolean deleted = dao.deleteStudent("REG003");
        assertTest("TC-08: Delete existing student", deleted, true);
        Student afterDelete = dao.searchByRegNo("REG003");
        assertTest("TC-08b: Verify student is removed", afterDelete == null, true);

        // ─── TC-09: Delete Non-Existent Student ──────────────────
        boolean deleteFail = dao.deleteStudent("REG999");
        assertTest("TC-09: Delete non-existent student", deleteFail, false);

        // ─── CLEANUP: Remove test data ───────────────────────────
        dao.deleteStudent("REG001");
        dao.deleteStudent("REG002");

        // ─── Results Summary ─────────────────────────────────────
        System.out.println("\n══════════════════════════════════════════════");
        System.out.println("    RESULTS:  " + passed + " PASSED  |  " + failed + " FAILED");
        System.out.println("══════════════════════════════════════════════\n");

        if (failed > 0) {
            System.exit(1);
        }
    }

    /**
     * Asserts that the actual value matches the expected value and prints result.
     */
    private static void assertTest(String testName, Object actual, Object expected) {
        if (actual.equals(expected)) {
            System.out.println("  ✅ PASS  " + testName);
            passed++;
        } else {
            System.out.println("  ❌ FAIL  " + testName
                    + "  (expected: " + expected + ", got: " + actual + ")");
            failed++;
        }
    }
}
