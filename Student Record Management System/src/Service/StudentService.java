package Service;

import Model.Grade;
import Model.Student;
import Exception.InvalidDataException;
import Exception.StudentNotFoundException;
import java.util.*;
import java.util.stream.Collectors;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) throws InvalidDataException {

        for (Student s : students) {
            if (s.getId().equals(student.getId())) {
                throw new InvalidDataException("Student ID already exists!");
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void removeStudent(String id) throws StudentNotFoundException {

        Student student = searchStudent(id);

        students.remove(student);

        System.out.println("Student removed successfully!");
    }

    public Student searchStudent(String id) throws StudentNotFoundException {

        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }

        throw new StudentNotFoundException("Student not found!");
    }

    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.displayInfo();
        }
    }

    public void showHighMarks() {

        System.out.println("\nStudents with marks >= 80:");

        students.stream()
                .filter(s -> s.getMarks() >= 80)
                .forEach(Student::displayInfo);
    }

    public void sortByMarks() {

        System.out.println("\nStudents sorted by marks:");

        students.stream()
                .sorted(Comparator.comparingDouble(Student::getMarks).reversed())
                .forEach(Student::displayInfo);
    }

    public void showAverageMarks() {

        double average = students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0);

        System.out.println("Average Marks: " + average);
    }

    public void groupByGrade() {

        Map<Grade, List<Student>> result = students.stream()
                .collect(Collectors.groupingBy(Student::getGrade));

        System.out.println("\nStudents grouped by grade:");

        result.forEach((grade, list) -> {
            System.out.println("\nGrade " + grade);

            list.forEach(s ->
                    System.out.println(s.getName() + " - " + s.getMarks())
            );
        });
    }

    public void countByGrade() {

        Map<Grade, Long> result = students.stream()
                .collect(Collectors.groupingBy(
                        Student::getGrade,
                        Collectors.counting()
                ));

        System.out.println("\nStudent count per grade:");

        result.forEach((grade, count) ->
                System.out.println(grade + ": " + count)
        );
    }

    public void showTopStudent() {

        Optional<Student> top = students.stream()
                .max(Comparator.comparingDouble(Student::getMarks));

        if (top.isPresent()) {
            System.out.println("\nTop Student:");
            top.get().displayInfo();
        } else {
            System.out.println("No student records found.");
        }
    }
}
