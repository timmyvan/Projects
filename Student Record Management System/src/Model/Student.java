package Model;

public class Student extends Person {

    private String id;
    private double marks;

    public Student(String id, String name, int age, double marks) {
        super(name, age);
        this.id = id;
        this.marks = marks;
    }

    public String getId() {
        return id;
    }

    public double getMarks() {
        return marks;
    }

    public Grade getGrade() {
        return Grade.getGrade(marks);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("ID: " + id);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());
        System.out.println("----------------------");
    }
}
