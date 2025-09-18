import java.util.*;
/*Student Grade Management 
Use Case: A teacher needs to map student names to their exam marks. 
Requirements: 
● Store student name and marks pairs 
● Retrieve marks by student name 
● Display all student-marks mappings 
Sample Input: 
Students and marks: "Amit" → 85, "Priya" → 92, "Rohan" → 78 
Expected Output: 
Grade Report: Amit:85, Priya:92, Rohan:78  */
public class Question_11 {
    public static void main(String[] args) {
        Map<String,Integer> students=new HashMap<>();
        students.put("Amit",85);
        students.put("Priya",92);
        students.put("Rohan",78);

         String searchStudent = "Priya";
        if (students.containsKey(searchStudent)) {
            System.out.println(searchStudent + "'s Marks: " + students.get(searchStudent));
        }

        System.out.print("Grade Report: ");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.print(entry.getKey() + ":" + entry.getValue() + ", ");
        }

        
    }
    
}
