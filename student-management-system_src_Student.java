public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private double gpa;

    public Student(int id, String name, String email, String course, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.gpa = gpa;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public double getGpa() { return gpa; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public String toCsv() {
        return id + "," + name + "," + email + "," + course + "," + gpa;
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Name: %-16s | Email: %-22s | Course: %-10s | GPA: %.2f",
                id, name, email, course, gpa);
    }
}
