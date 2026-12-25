import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Student implements Serializable {
    String id;
    String name;
    Map<String, Integer> subjectMarks = new HashMap<>();

    public Student(String id, String name){
        this.id = id;
        this.name = name;
    }
    public int getTotalMarks(){
        return subjectMarks.values()
                .stream().mapToInt(mark -> mark).sum();
    }

    public double getAverageMarks(){
        return subjectMarks.values()
                .stream().mapToInt(mark -> mark).average().orElse(0);
    }
    public String toString() {
        return "Student ID: " + id +
                "\nName: " + name +
                "\nSubjects: " + subjectMarks +
                "\nTotal Marks: " + getTotalMarks() +
                "\nAverage: " + String.format("%.2f", getAverageMarks());
    }
}
