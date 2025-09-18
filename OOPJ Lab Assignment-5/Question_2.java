import java.util.*;
/* Lab Access Queue System 
Use Case: A computer lab needs to manage students waiting for access using a first-come-first-served 
system. 
Requirements: 
● Students join the queue for lab access 
● Process students in FIFO order 
● Display remaining queue 
Sample Input: 
Enqueue: "Amit", "Priya", "Rohan" 
Dequeue: 1 student 
Expected Output: 
Queue: Priya, Rohan */
public class Question_2 {
    public static void main(String[] args){

    Queue<String> Students=new LinkedList<>();
    Students.add("Amit");
    Students.add("Priya");
    Students.add("Rohan");

    Students.poll();//remove Amit (From first line).
    System.out.println("Queue: "+ String.join(", ",Students));

    }
}
