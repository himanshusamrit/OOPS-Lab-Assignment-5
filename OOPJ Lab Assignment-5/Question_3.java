import java.util.*;
/*Daily Task Tracker 
Use Case: A student wants to track their daily tasks and mark completed ones. 
Requirements: 
● Add tasks to the list 
● Mark tasks as completed (remove them) 
● Display remaining tasks 
Sample Input: 
Add tasks: "Study Java", "Complete Assignment", "Exercise" 
Complete task: "Exercise" 
Expected Output: 
Remaining tasks: Study Java, Complete Assignment  */
public class Question_3 {
    public static void main(String[] args){
        ArrayList<String> tasks=new ArrayList<>();
        tasks.add("Study Java");
        tasks.add("Complete Assignment");
        tasks.add("Exercise");

        tasks.remove("Exercise");
        System.out.println("Remaining tasks: "+ String.join(", ",tasks));
    }
    
}
