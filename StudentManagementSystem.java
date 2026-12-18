import java.io.*;
import java.util.*;

/**
 * Beginner-friendly Student Management System.
 * Features: add, view, search, update, delete, save and load student records.
 */
public class StudentManagementSystem {
    private static final String FILE_NAME = "students.txt";

    // ArrayList stores the student records.
    private static final ArrayList<Student> students = new ArrayList<Student>();

    // HashMap provides quick lookup by student ID.
    private static final HashMap<Integer, Student> studentsById = new HashMap<Integer, Student>();

    // HashSet prevents duplicate student IDs.
    private static final HashSet<Integer> usedIds = new HashSet<Integer>();

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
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
                    saveToFile();
                    System.out.println("Records saved. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1 to 6.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Save and Exit");
    }

    // Method overloading: addStudent() uses input; addStudent(...) accepts values.
    private static void addStudent() {
        int id = readInt("Enter student ID: ");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        int age = readInt("Enter age: ");
        System.out.print("Enter course: ");
        String course = scanner.nextLine().trim();

        addStudent(id, name, age, course);
    }

    private static void addStudent(int id, String name, int age, String course) {
        if (id <= 0 || name.isEmpty() || course.isEmpty() || age <= 0) {
            System.out.println("Invalid student details. ID and age must be positive; name and course are required.");
            return;
        }
        if (usedIds.contains(id)) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        Student student = new Student(id, name, age, course);
        students.add(student);
        studentsById.put(id, student);
        usedIds.add(id);
        System.out.println("Student added successfully.");
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- Student Records ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        Student student = studentsById.get(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(student);
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        Student student = studentsById.get(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();
        int age = readInt("Enter new age: ");
        System.out.print("Enter new course: ");
        String course = scanner.nextLine().trim();

        if (name.isEmpty() || age <= 0 || course.isEmpty()) {
            System.out.println("Invalid details. Update cancelled.");
            return;
        }

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        Student student = studentsById.remove(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        usedIds.remove(id);
        System.out.println("Student deleted successfully.");
    }

    // Reads an integer safely and handles invalid input with exception handling.
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // File writing: saves all records to students.txt.
    private static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student student : students) {
                writer.write(student.toFileRecord());
                writer.newLine();
            }
            System.out.println("Student records saved to " + FILE_NAME);
        } catch (IOException exception) {
            System.out.println("Error saving records: " + exception.getMessage());
        }
    }

    // File reading: loads saved records when the application starts.
    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split("\\|", -1);
                    if (parts.length != 4) {
                        continue;
                    }

                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String course = parts[3];

                    if (!usedIds.contains(id)) {
                        Student student = new Student(id, name, age, course);
                        students.add(student);
                        studentsById.put(id, student);
                        usedIds.add(id);
                    }
                } catch (NumberFormatException exception) {
                    System.out.println("Skipping an invalid record in the data file.");
                }
            }
            System.out.println("Loaded " + students.size() + " student record(s).");
        } catch (IOException exception) {
            System.out.println("Error reading records: " + exception.getMessage());
        }
    }
}

class Student {
    private final int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() {
        return id;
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

    public String toFileRecord() {
        return id + "|" + name.replace("|", " ") + "|" + age + "|" + course.replace("|", " ");
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Course: " + course;
    }
}
