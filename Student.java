public class Student {
    private int id;
    private String name;
    private double grade;

    // Constructor
    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getGrade() { return grade; }

    // Business logic
    public boolean isPass() {
        return grade >= 50;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name +
                " | Grade: " + grade +
                " | Status: " + (isPass() ? "Pass" : "Fail"));
    }
}
