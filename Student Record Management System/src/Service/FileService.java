package Service;

import Model.Student;
import Exception.InvalidDataException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileService {

    private static final String FILE_NAME = "students.txt";

    public List<Student> loadStudents() throws IOException {

        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            br.readLine();

            while ((line = br.readLine()) != null) {

                try {
                    String[] data = line.split(",", -1);

                    if (data.length != 4) {
                        throw new InvalidDataException("Invalid file format");
                    }

                    String id = data[0].trim();
                    String name = data[1].trim();
                    int age = Integer.parseInt(data[2].trim());
                    double marks = Double.parseDouble(data[3].trim());

                    if (id.isEmpty() || name.isEmpty()) {
                        throw new InvalidDataException("ID or name is empty");
                    }

                    if (age <= 0 || marks < 0 || marks > 100) {
                        throw new InvalidDataException("Invalid age or marks");
                    }

                    Student student = new Student(id, name, age, marks);

                    students.add(student);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid number in line: " + line);

                } catch (InvalidDataException e) {
                    System.out.println("Invalid data: " + e.getMessage());
                }
            }
        }

        System.out.println("Students loaded successfully!");

        return students;
    }

    public void saveStudents(List<Student> students) throws IOException {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE_NAME))) {

            bw.write("id,name,age,marks");
            bw.newLine();

            for (Student s : students) {

                bw.write(
                        s.getId() + "," +
                                s.getName() + "," +
                                s.getAge() + "," +
                                s.getMarks()
                );

                bw.newLine();
            }
        }

        System.out.println("Students saved successfully!");
    }
}
