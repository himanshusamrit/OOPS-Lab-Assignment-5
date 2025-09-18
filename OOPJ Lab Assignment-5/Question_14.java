import java.util.*;
/*  Grade Update System 
Use Case: Update a student's marks in the grading system. 
Requirements: 
● Store student grades 
● Update existing student's marks 
● Display updated information 
Sample Input: 
Initial: "Rohan" → 78 
Update: "Rohan" → 88 
Expected Output: 
Updated Grade: Rohan:88 
C*/
public class Question_14 {
    public static void main(String[] args){
        Map<String,Integer> student=new HashMap<>();
        student.put("Rohan",78);

        student.put("Rohan",88);
        System.out.println("Updated Grade: "+student.get("Rohan"));

    }
    
}
