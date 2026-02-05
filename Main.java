import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Map<Integer, String> students = new HashMap<>();

        System.out.println("---- ADD STUDENTS ----");
        try {
            manager.addStudent(students, 1, "Alice");  
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            manager.addStudent(students, 2, "Bob");    
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            manager.addStudent(students, -3, "John");   
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            manager.addStudent(students, 3, "");        
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n---- SEARCH ----");
        manager.searchStudent(students, 1);  
        manager.searchStudent(students, 10); 

        System.out.println("\n---- REMOVE ----");
        manager.removeStudent(students, 2);
        manager.removeStudent(students, 5);

        System.out.println("\n---- SORT ----");
        Map<Integer, String> sortedStudents = manager.sortStudents(students);
        if (sortedStudents != null) {
            System.out.println(sortedStudents);
        }

        System.out.println("\n---- HIGHEST & LOWEST ID ----");
        manager.findStudentWithHighestId(students);
        manager.findStudentWithLowestId(students);

        System.out.println("\n---- NULL TEST ----");

        manager.addStudent(null, 4, "Chris");
    }
}
