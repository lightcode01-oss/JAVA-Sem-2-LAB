import java.util.*;

public class StudentArrayList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        // Add
        students.add("Rahul");
        students.add("Amit");
        students.add("Priya");

        // Insert
        students.add(1, "Neha");

        // Search
        System.out.println("Is Rahul present? " + students.contains("Rahul"));

        // Remove
        students.remove("Amit");

        // Update
        students.set(0, "Rohan");

        // Display
        System.out.println("Student List: " + students);
    }
}