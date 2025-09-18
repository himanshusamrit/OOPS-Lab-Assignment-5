import java.util.*;
/*Alphabetical Student Directory 
Use Case: A school wants to maintain student names in alphabetical order. 
Requirements: 
● Add student names 
● Automatically maintain alphabetical sorting 
● Display sorted name 
Sample Input: 
Students: "Rohan", "Amit", "Priya" 
Expected Output: 
Students: Amit, Priya, Rohan */
public class Question_7 {
    public static void main(String[] args){
        Set<String> Students=new TreeSet<>();
        Students.add("Rohan");
        Students.add("Amit");
        Students.add("Priya");

        System.out.println("Students: "+String.join(", ",Students));
    }
    
}
