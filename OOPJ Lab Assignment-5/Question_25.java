import java.util.*;
/*Command History Tracker 
Use Case: Store recent commands in a terminal with limited history. 
Requirements: 
● Maintain last 3 commands 
● Remove oldest when limit exceeded 
● Display recent commands 
Sample Input: 
Commands: "ls", "pwd", "cd ..", "mkdir" 
History limit: 3 
Expected Output: 
Recent Commands: pwd, cd .., mkdir */
public class Question_25 {
    public static void main(String[] args){
        int limit=3;
        Queue<String> student=new LinkedList<>();
        String[] commands={"ls", "pwd", "cd ..", "mkdir"};

        for(String s : commands){
            if(student.size()==limit){
                student.poll();
            }
            student.add(s);
            
        }
        System.out.println("Recent Commands: "+String.join(", ",student));
    }
    
}
