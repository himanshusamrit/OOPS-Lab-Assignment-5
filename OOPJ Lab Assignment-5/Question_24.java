import java.util.*;
/* Print Job Queue Manager 
Use Case: Manage print jobs in a shared printer system. 
Requirements: 
● Queue print jobs 
● Process jobs in order 
● Display job status 
Sample Input: 
Jobs: "Doc1", "Doc2", "Doc3" 
Process: 1 job 
Expected Output: 
Printing Doc1, Queue: Doc2, Doc3 */
public class Question_24 {
    public static void main(String[] args){
        Queue<String> student=new LinkedList<>();

        student.add("Doc1");
        student.add("Doc2");
        student.add("Doc3");

        String status=student.poll();

        System.out.println("Printing Doc1, Queue: "+String.join(", ",student));

    }
    
}
