import java.io.*;
import java.util.*;

public class StudentManager {
    private final Map<Integer, Student> studentMap = new HashMap<>();
    private final Set<String> registeredEmails = new HashSet<>();
    private static final String FILE_NAME = "students.csv";

    public void addStudent(Student s) throws StudentValidationException {
        if (studentMap.containsKey(s.getId())) {
            throw new StudentValidationException("Duplicate Student ID: " + s.getId());
        }
        if (!registeredEmails.add(s.getEmail().toLowerCase())) {
            throw new StudentValidationException("Email already registered: " + s.getEmail());
        }
        if (s.getGpa() < 0.0 || s.getGpa() > 10.0) {
            registeredEmails.remove(s.getEmail().toLowerCase());
            throw new StudentValidationException("GPA must be between 0.0 and 10.0.");
        }
        studentMap.put(s.getId(), s);
    }

    public void editStudent(int id, String newName, String newCourse, double newGpa)
            throws StudentValidationException {
        Student s = studentMap.get(id);
        if (s == null) {
            throw new StudentValidationException("Student ID not found: " + id);
        }
        if (newGpa < 0.0 || newGpa > 10.0) {
            throw new StudentValidationException("GPA must be between 0.0 and 10.0.");
        }
        s.setName(newName);
        s.setCourse(newCourse);
        s.setGpa(newGpa);
    }

    public boolean deleteStudent(int id) {
        Student removed = studentMap.remove(id);
        if (removed != null) {
            registeredEmails.remove(removed.getEmail().toLowerCase());
            return true;
        }
        return false;
    }

    // Overloaded Search 1: By ID
    public Student searchStudent(int id) {
        return studentMap.get(id);
    }

    // Overloaded Search 2: By Name (partial, case-insensitive)
    public List<Student> searchStudent(String nameQuery) {
        List<Student> matches = new ArrayList<>();
        for (Student s : studentMap.values()) {
            if (s.getName().toLowerCase().contains(nameQuery.toLowerCase())) {
                matches.add(s);
            }
        }
        return matches;
    }

    public List<Student> getAllStudentsSortedById() {
        List<Student> list = new ArrayList<>(studentMap.values());
        list.sort(Comparator.comparingInt(Student::getId));
        return list;
    }

    public void saveToFile() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : getAllStudentsSortedById()) {
                bw.write(s.toCsv());
                bw.newLine();
            }
        }
    }

    public void loadFromFile() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0].trim());
                    double gpa = Double.parseDouble(parts[4].trim());
                    Student s = new Student(id, parts[1].trim(), parts[2].trim(), parts[3].trim(), gpa);
                    studentMap.put(id, s);
                    registeredEmails.add(s.getEmail().toLowerCase());
                }
            }
        }
    }
}
