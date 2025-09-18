import java.util.*;
/*Text Editor Undo System 
Use Case: Implement undo functionality for a text editor. 
Requirements: 
● Track user actions in order 
● Implement undo operation (LIFO) 
● Display current action history 
Sample Input: 
Actions: "Type A", "Type B", "Delete" 
Operation: Undo last action 
Expected Output: 
Current actions: Type A, Type B */
public class Question_21 {
    public static void main(String[] args){
        Stack<String> action=new Stack<>();

        action.push("Type A");
        action.push("Type B");
        action.push("Delete");

        if(!action.isEmpty()){
            action.pop();

        }
        System.out.println("Current actions: "+String.join(", ",action));
        

    }
    
}
