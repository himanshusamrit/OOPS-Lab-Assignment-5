import java.util.*;
/*Ticket Booking Queue 
Use Case: Manage customer service in a ticket booking system. 
Requirements: 
● Queue customers for service 
● Serve customers in FIFO order 
● Display current queue status 
Sample Input: 
Queue: "Amit", "Priya", "Rohan" 
Serve: 1 customer 
Expected Output: 
Serving: Amit, Queue: Priya, Rohan */
public class Question_22 {
    public static void main(String[] args){
        Queue<String> students=new LinkedList<>();
        students.add("Amit");
        students.add("Priya");
        students.add("Rohan");

        String seved=students.poll();

        System.out.println("Serving: "+String.join(", ",students));


    }
    
}
