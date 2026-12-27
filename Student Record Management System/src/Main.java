import Model.Student;
import Service.FileService;
import Service.StudentService;
import Exception.InvalidDataException;
import Exception.StudentNotFoundException;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static StudentService stuService = new StudentService();
    static FileService fileService = new FileService();

    public static void main(String[] args) throws Exception {

        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD MANAGEMENT =====");
            System.out.println("1. Load students from file");
            System.out.println("2. Add new student");
            System.out.println("3. Remove student");
            System.out.println("4. Search student");
            System.out.println("5. Show all students");
            System.out.println("6. Stream Reports");
            System.out.println("7. Save to file");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {

                    case 1:
                        loadStudents();
                        break;

                    case 2:
                        addStudent();
                        break;

                    case 3:
                        removeStudent();
                        break;

                    case 4:
                        searchStudent();
                        break;

                    case 5:
                        stuService.displayAllStudents();
                        break;

                    case 6:
                        showReports();
                        break;

                    case 7:
                        saveStudents();
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InvalidDataException | StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (IOException e) {
                System.out.println("File Error: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }

    public static void loadStudents() throws IOException {

        List<Student> students = fileService.loadStudents();

        stuService.setStudents(students);

    }

    public static void addStudent() throws InvalidDataException {

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        if (id.trim().isEmpty() || name.trim().isEmpty()) {
            throw new InvalidDataException("ID and name cannot be empty!");
        }

        if (age <= 0 || marks < 0 || marks > 100) {
            throw new InvalidDataException("Invalid age or marks!");
        }

        Student student = new Student(id, name, age, marks);

        stuService.addStudent(student);

    }

    public static void removeStudent() throws StudentNotFoundException {

        System.out.print("Enter student ID: ");
        String id = sc.nextLine();

        stuService.removeStudent(id);

    }

    public static void searchStudent() throws StudentNotFoundException {

        System.out.print("Enter student ID: ");
        String id = sc.nextLine();

        Student student = stuService.searchStudent(id);

        System.out.println("\nStudent Found:");
        student.displayInfo();

    }

    public static void showReports() {

        System.out.println("\n===== STREAM REPORTS =====");

        stuService.showTopStudent();
        stuService.showHighMarks();
        stuService.sortByMarks();
        stuService.showAverageMarks();
        stuService.groupByGrade();
        stuService.countByGrade();

    }

    public static void saveStudents() throws IOException {

        fileService.saveStudents(stuService.getStudents());

    }
}
