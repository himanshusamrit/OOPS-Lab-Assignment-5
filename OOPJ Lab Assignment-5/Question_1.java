import java.util.*;
/* Student Names Management System 
Use Case: A school administrator needs to maintain a list of student names for a class roster. 
Requirements: 
● Add student names to the roster 
● Display all students 
● Remove a student from the roster 
Sample Input: 
Add students: "Amit", "Priya", "Rohan" 
Remove student: "Priya" 
Expected Output: 
Students: Amit, Rohan */
public class Question_1 {
    public static void main(String[] args) {
    List<String> roster=new ArrayList<>();
    roster.add("Amit");
    roster.add("Priya");
    roster.add("Rohan");

    roster.remove("Priya");
    System.out.println("Students: "+String.join(", ", roster));
   
}
}
