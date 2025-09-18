import java.util.*;
/* Grade-Based Student Filter 
Use Case: Remove students with failing grades from the honor roll. 
Requirements: 
● Store student grades in a map 
● Remove students with marks below 60 
● Display remaining student 
Sample Input: 
Student grades: "Amit" → 85, "Priya" → 52, "Rohan" → 78 
Filter threshold: 60 
Expected Output: 
Honor Roll: Amit:85, Rohan:78 */
public class Question_16 {
    public static void main(String[] args) {
        Map<String, Integer> studentGrades = new HashMap<>();
        studentGrades.put("Amit", 85);
        studentGrades.put("Priya", 52);
        studentGrades.put("Rohan", 78);

        int threshold = 60;

        studentGrades.entrySet().removeIf(entry -> entry.getValue() < threshold);

        System.out.println("Honor Roll:");
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
    
}
