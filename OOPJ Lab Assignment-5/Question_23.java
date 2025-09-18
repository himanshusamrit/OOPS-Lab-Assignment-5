import java.util.*;
/*: Browser History Management 
Use Case: Maintain browser history with back functionality. 
Requirements: 
● Store visited pages 
● Implement back navigation (LIFO) 
● Display current history 
Sample Input: 
Pages visited: "Google", "YouTube", "GFG" 
Action: Back (1 page) 
Expected Output: 
Current history: Google, YouTube */
public class Question_23 {
    public static void main(String[] args){
        Stack<String> student=new Stack<>();

        student.push("Google");
        student.push("YouTube");
        student.push("GFG");

        if(!student.isEmpty()){
            student.pop();
        }

        System.out.println("Current history: "+String.join(", ",student));

    }
    
}
