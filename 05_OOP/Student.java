public class Student {
    private String name;
    private int rollNumber;
    private double mark;

    public Student(String name, int rollNumber, double mark) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.mark = mark;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Mark: " + mark);
    }

    public static void main(String[] args) {
        Student student = new Student("Arun", 101, 85.5);
        student.displayDetails();
    }
}
