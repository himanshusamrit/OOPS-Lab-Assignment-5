import java.util.*;
/*Event Attendance Counter 
Use Case: Count unique attendees at an event, handling duplicate check-ins. 
Requirements: 
● Record attendee names 
● Count only unique attendees 
● Handle duplicate entries 
Sample Input: 
Attendees: "Amit", "Rohan", "Amit", "Priya" 
Expected Output: 
Total unique attendees: 3 */
public class Question_9 {
    public static void main(String[] args) {
        Set<String> names=new HashSet<>();
        String attendees[]={"Amit", "Rohan", "Amit", "Priya" };

        for(String n: attendees){
            names.add(n);
        }
        System.out.println("Total unique attendees: "+names.size());


        
    }
    
}
