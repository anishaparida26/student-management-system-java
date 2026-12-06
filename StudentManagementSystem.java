import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Studentmanagementsystem {

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    private static final Path FILE =
            Paths.get("students.txt");

    private static int nextId = 1;

    // STUDENT CLASS
    static class Student {

        private int id;
        private String name;
        private String course;

        public Student(int id, String name, String course) {
            this.id = id;
            this.name = name;
            this.course = course;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getCourse() {
            return course;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setCourse(String course) {
            this.course = course;
        }

        public void display() {
            System.out.println(
                "ID: " + id +
                " | Name: " + name +
                " | Course: " + course
            );
        }
    }


    // MAIN METHOD
    public static void main(String[] args) {

        loadStudents();

        System.out.println("================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            int choice = readInt("\nEnter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    saveStudents();
                    System.out.println("Thank you for using the system!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }


    // ADD STUDENT
    private static void addStudent() {

        System.out.println("\n--- Add Student ---");

        String name = readText("Enter student name: ");
        String course = readText("Enter course: ");

        Student student =
                new Student(nextId++, name, course);

        students.add(student);

        saveStudents();

        System.out.println("Student added successfully!");
        System.out.println("Student ID: " + student.getId());
    }


    // VIEW ALL STUDENTS
    private static void viewStudents() {

        System.out.println("\n--- Student Records ---");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.display();
        }
    }


    // SEARCH STUDENT
    private static void searchStudent() {

        System.out.println("\n--- Search Student ---");

        int id = readInt("Enter student ID: ");

        Student student = findStudent(id);

        if (student != null) {
            System.out.println("Student found:");
            student.display();
        } else {
            System.out.println("Student not found.");
        }
    }


    // UPDATE STUDENT
    private static void updateStudent() {

        System.out.println("\n--- Update Student ---");

        int id = readInt("Enter student ID: ");

        Student student = findStudent(id);

        if (student != null) {

            String name = readText("Enter new name: ");
            String course = readText("Enter new course: ");

            student.setName(name);
            student.setCourse(course);

            saveStudents();

            System.out.println("Student updated successfully!");

        } else {
            System.out.println("Student not found.");
        }
    }


    // DELETE STUDENT
    private static void deleteStudent() {

        System.out.println("\n--- Delete Student ---");

        int id = readInt("Enter student ID: ");

        Student student = findStudent(id);

        if (student != null) {

            students.remove(student);

            saveStudents();

            System.out.println("Student deleted successfully!");

        } else {
            System.out.println("Student not found.");
        }
    }


    // FIND STUDENT BY ID
    private static Student findStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }


    // SAVE STUDENTS TO FILE
    private static void saveStudents() {

        List<String> records = new ArrayList<>();

        for (Student student : students) {

            records.add(
                student.getId() + "|" +
                student.getName() + "|" +
                student.getCourse()
            );
        }

        try {
            Files.write(
                FILE,
                records,
                StandardCharsets.UTF_8
            );

        } catch (IOException e) {
            System.out.println("Error saving student records.");
        }
    }


    // LOAD STUDENTS FROM FILE
    private static void loadStudents() {

        if (!Files.exists(FILE)) {
            return;
        }

        try {

            List<String> records =
                    Files.readAllLines(FILE, StandardCharsets.UTF_8);

            for (String record : records) {

                String[] data = record.split("\\|", -1);

                if (data.length == 3) {

                    try {
                        int id = Integer.parseInt(data[0]);

                        Student student = new Student(
                            id, data[1], data[2]
                        );

                        students.add(student);

                        if (id >= nextId) {
                            nextId = id + 1;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid student record.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading student records.");
        }
    }


    // READ VALID INTEGER INPUT
    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }


    // READ VALID TEXT INPUT
    private static String readText(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty() && !input.contains("|")) {
                return input;
            }

            System.out.println("Enter valid text without the | symbol.");
        }
    }
}
