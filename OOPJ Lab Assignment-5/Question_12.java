import java.util.*;
/*Attendance Tracking System 
Use Case: Track student attendance percentages in alphabetical order. 
Requirements: 
● Map student names to attendance percentages 
● Maintain alphabetical order of students 
● Display sorted attendance report 
Sample Input: 
Attendance: "Amit" → 90, "Rohan" → 85, "Priya" → 95 
Expected Output: 
Attendance Report: Amit:90, Priya:95, Rohan:85 */
public class Question_12 {
    public static void main(String[] args){
        Map<String,Integer> attendance =new TreeMap<>();
        attendance.put("Amit", 90);
        attendance.put("Rohan", 85);
        attendance.put("Priya", 95);

        System.out.print("Attendance Report: ");
        int count = 0;
        int total = attendance.size();

        for (Map.Entry<String, Integer> entry : attendance.entrySet()) {
            System.out.print(entry.getKey() + ":" + entry.getValue());
            count++;
            if (count < total) {
                System.out.print(", ");
            }
        }
    }
    
}
