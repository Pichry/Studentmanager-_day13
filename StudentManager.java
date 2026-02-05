import java.util.Map;
import java.util.TreeMap;

public class StudentManager {


    public void addStudent(Map<Integer, String> students, int studentId, String name) {
        try {
            if (studentId <= 0) {
                throw new IllegalArgumentException("Error: Student ID cannot be negative or zero!");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Error: Student name cannot be empty!");
            }

            students.put(studentId, name);
            System.out.println("Student added: ID = " + studentId + ", Name = " + name);

        } catch (NullPointerException e) {
            System.out.println("Error: Student map or value is null!");
        }
    }


    public Map<Integer, String> sortStudents(Map<Integer, String> students) {
        try {
            TreeMap<Integer, String> sorted = new TreeMap<>(students);
            System.out.println("Students sorted by ID.");
            return sorted;
        } catch (NullPointerException e) {
            System.out.println("Error: Cannot sort a null map!");
            return null;
        }
    }


    public void searchStudent(Map<Integer, String> students, int studentId) {
        try {
            if (students.containsKey(studentId)) {
                System.out.println("Student found: ID = " + studentId +
                        ", Name = " + students.get(studentId));
            } else {
                System.out.println("Student not found.");
            }
        } catch (NullPointerException e) {
            System.out.println("Error: Student map is null!");
        }
    }

    public void removeStudent(Map<Integer, String> students, int studentId) {
        try {
            if (students.remove(studentId) != null) {
                System.out.println("Student removed with ID = " + studentId);
            } else {
                System.out.println("Error: Student not found, cannot remove.");
            }
        } catch (NullPointerException e) {
            System.out.println("Error: Student map is null!");
        }
    }


    public void findStudentWithHighestId(Map<Integer, String> students) {
        try {
            TreeMap<Integer, String> sorted = new TreeMap<>(students);
            int maxId = sorted.lastKey();
            System.out.println("Highest ID Student: ID = " + maxId +
                    ", Name = " + sorted.get(maxId));
        } catch (NullPointerException e) {
            System.out.println("Error: Student map is null!");
        }
    }


    public void findStudentWithLowestId(Map<Integer, String> students) {
        try {
            TreeMap<Integer, String> sorted = new TreeMap<>(students);
            int minId = sorted.firstKey();
            System.out.println("Lowest ID Student: ID = " + minId +
                    ", Name = " + sorted.get(minId));
        } catch (NullPointerException e) {
            System.out.println("Error: Student map is null!");
        }
    }
}
