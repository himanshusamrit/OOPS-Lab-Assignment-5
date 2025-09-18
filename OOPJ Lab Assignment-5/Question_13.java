import java.util.*;
/*  Student Registration Order Tracker 
Use Case: Maintain the order in which students registered for a course. 
Requirements: 
● Record registration order 
● Map student names to roll numbers 
● Preserve insertion order 
Sample Input: 
Registrations: "Amit" → 101, "Rohan" → 102, "Priya" → 103 
Expected Output: 
Registration Order: Amit:101, Rohan:102, Priya:103*/
public class Question_13 {
    public static void main(String[] args){
        Map<String, Integer> registrations = new LinkedHashMap<>();

        registrations.put("Amit", 101);
        registrations.put("Rohan", 102);
        registrations.put("Priya", 103);

        System.out.print("Registration Order: ");
        int count = 0;
        int total = registrations.size();

        for (Map.Entry<String, Integer> entry : registrations.entrySet()) {
            System.out.print(entry.getKey() + ":" + entry.getValue());
            count++;
            if (count < total) {
                System.out.print(", ");
            }
        }
        

    }
    
}
