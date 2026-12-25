
import java.io.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class Main {

    static List<Student> allStudent = new ArrayList<>();
    static Set<String> allID = new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadStudents();

        int choice;

        do {
            System.out.println("=======================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Calculate Results");
            System.out.println("6. Save Students");
            System.out.println("7. Exit");
            System.out.println("=======================");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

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
                    deleteStudent();
                    break;
                case 5:
                    calculateResults();
                    break;
                case 6:
                    saveStudents();
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }


    public static void addStudent() {

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        if (allID.contains(id)) {
            System.out.println("ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        Student s = new Student(id, name);

        String[] subjects = {"English", "Math", "Science"};

        for (String subject : subjects) {

            System.out.print("Enter " + subject + " mark: ");
            int mark = sc.nextInt();

            while (mark < 0 || mark > 100) {
                System.out.print("Invalid! Enter mark (0-100): ");
                mark = sc.nextInt();
            }

            s.subjectMarks.put(subject, mark);
        }

        sc.nextLine();

        allStudent.add(s);
        allID.add(id);

        System.out.println("Student added!");
    }

    public static void viewStudents() {

        System.out.println("==== All Students ====");

        for (Student s : allStudent) {
            System.out.println(s);
        }
    }

    public static void searchStudent() {

        System.out.print("Enter ID: ");
        String search = sc.nextLine();

        for (Student s : allStudent) {

            if (s.id.equalsIgnoreCase(search)) {

                System.out.println(s);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public static void deleteStudent() {

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < allStudent.size(); i++) {

            if (allStudent.get(i).id.equalsIgnoreCase(id)) {

                allID.remove(allStudent.get(i).id);
                allStudent.remove(i);

                found = true;
                System.out.println("Student deleted!");
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    public static void calculateResults() {

        for (Student s : allStudent) {

            CompletableFuture.runAsync(() -> {

                System.out.println("\nStudent: " + s.name);
                System.out.println("Total: " + s.getTotalMarks());
                System.out.println("Average: " +
                        String.format("%.2f", s.getAverageMarks()));

            }).join();
        }
    }

    public static void saveStudents() {

        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("students.dat"));

            out.writeObject(allStudent);
            out.close();

            PrintWriter writer = new PrintWriter("students.dat");

            for (Student s : allStudent) {
                writer.println(s);
            }

            writer.close();

            System.out.println("Data saved!");

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    public static void loadStudents() {

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("students.dat"));

            allStudent = (List<Student>) in.readObject();
            in.close();

            for (Student s : allStudent) {
                allID.add(s.id);
            }

            System.out.println("Data loaded!");

        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }
}
