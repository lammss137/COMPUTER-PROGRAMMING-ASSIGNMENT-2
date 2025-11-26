import java.util.ArrayList;
import java.util.Scanner;

public class CPA2 {

// Student data model
static class Student {
    String name, id, course;
    int totalSessions, attendedSessions;
    double mark1, mark2, mark3, total, average;
    char grade;
    double attendancePercent;

    public Student(String name, String id, String course,
                   int totalSessions, int attendedSessions,
                   double m1, double m2, double m3) {

        this.name = name;
        this.id = id;
        this.course = course;
        this.totalSessions = totalSessions;
        this.attendedSessions = attendedSessions;

        this.attendancePercent = calculateAttendancePercentage(totalSessions, attendedSessions);

        this.mark1 = m1;
        this.mark2 = m2;
        this.mark3 = m3;

        this.total = m1 + m2 + m3;
        this.average = total / 3.0;
        this.grade = calculateGrade(this.average);
    }
}

static ArrayList<Student> studentList = new ArrayList<>();
static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {
    int choice;

    while (true) {
        printMainMenu();
        System.out.print("Enter choice: ");
        choice = getValidInt();

        switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                viewAllStudents();
                break;
            case 3:
                System.out.println("Exiting program... Goodbye!");
                sc.close();
                return;
            default:
                System.out.println("Invalid choice. Try again.\n");
        }
    }
}

private static void printMainMenu() {
    System.out.println("\n==================== MAIN MENU ====================");
    System.out.println("1. Add New Student");
    System.out.println("2. View All Students");
    System.out.println("3. Exit");
    System.out.println("===================================================");
}

private static void addStudent() {
    sc.nextLine(); // clear buffer

    System.out.print("Enter student name: ");
    String name = sc.nextLine().trim();

    System.out.print("Enter student ID: ");
    String id = sc.nextLine().trim();

    System.out.print("Enter course: ");
    String course = sc.nextLine().trim();

    System.out.print("Enter TOTAL sessions: ");
    int totalSessions = getValidInt();

    int attendedSessions;
    while (true) {
        System.out.print("Enter ATTENDED sessions: ");
        attendedSessions = getValidInt();
        if (attendedSessions <= totalSessions) break;
        System.out.println("Attended sessions cannot exceed total sessions.");
    }

    double m1 = getValidMark("Subject 1");
    double m2 = getValidMark("Subject 2");
    double m3 = getValidMark("Subject 3");

    Student s = new Student(name, id, course, totalSessions, attendedSessions, m1, m2, m3);
    studentList.add(s);
    System.out.println("\nStudent added successfully!");
}

private static void viewAllStudents() {
    if (studentList.isEmpty()) {
        System.out.println("\nNo students available to display.\n");
        return;
    }

    System.out.println("\n==================== STUDENT REPORTS ====================");
    for (Student s : studentList) {
        printStudentReport(s);
    }
}

private static void printStudentReport(Student s) {
    System.out.println("\n--------------------------------------------------------");
    System.out.println("Name    : " + s.name);
    System.out.println("ID      : " + s.id);
    System.out.println("Course  : " + s.course);
    System.out.println("--------------------------------------------------------");
    System.out.println("Attendance:");
    System.out.printf("Total Sessions    : %d%n", s.totalSessions);
    System.out.printf("Attended Sessions : %d%n", s.attendedSessions);
    System.out.printf("Attendance %%      : %.2f%%%n", s.attendancePercent);
    System.out.println("Attendance Remark : " + (s.attendancePercent < 75 ? "LOW attendance — please improve!" : "Good attendance."));
    System.out.println("--------------------------------------------------------");
    System.out.println("Marks:");
    System.out.printf("Subject 1 : %.2f%n", s.mark1);
    System.out.printf("Subject 2 : %.2f%n", s.mark2);
    System.out.printf("Subject 3 : %.2f%n", s.mark3);
    System.out.println("--------------------------------------------------------");
    System.out.printf("Total Marks : %.2f%n", s.total);
    System.out.printf("Average     : %.2f%n", s.average);
    System.out.printf("Grade       : %c%n", s.grade);
    System.out.println("--------------------------------------------------------");
}

// Utilities
private static double calculateAttendancePercentage(int total, int attended) {
    if (total == 0) return 0;
    return ((double) attended / total) * 100;
}

private static char calculateGrade(double avg) {
    if (avg >= 80) return 'A';
    if (avg >= 70) return 'B';
    if (avg >= 60) return 'C';
    if (avg >= 50) return 'D';
    return 'F';
}

private static double getValidMark(String subject) {
    double mark;
    while (true) {
        System.out.print("Enter mark for " + subject + " (0 - 100): ");
        try {
            mark = Double.parseDouble(sc.nextLine().trim());
            if (mark >= 0 && mark <= 100) return mark;
            System.out.println("Invalid! Must be 0–100.");
        } catch (Exception e) {
            System.out.println("Invalid! Enter numeric only.");
        }
    }
}

private static int getValidInt(){
    while (true) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.print("Invalid input. Enter a number: ");
        }
    }
}

}
