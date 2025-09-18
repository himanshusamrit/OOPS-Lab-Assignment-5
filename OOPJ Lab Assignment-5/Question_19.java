import java.util.*;
/*Grade Report Generator 
Use Case: Display all student grades using proper iteration techniques. 
Requirements: 
● Iterate through student-grade mappings 
● Display formatted grade report 
● Use Iterator pattern 
Sample Input: 
Student grades: "Amit" → 85, "Priya" → 92 
Expected Output: 
Grade Report: Amit:85, Priya:92 */
public class Question_19 {
    public static void main(String[] args){
        Map<String,Integer> student=new LinkedHashMap<>();

        student.put("Amit",85);
        student.put("Priya",92);

        Iterator<Map.Entry<String,Integer>> iterator =student.entrySet().iterator();
        System.out.println("Grade Report: ");
        while(iterator.hasNext()){
            Map.Entry<String,Integer> entry=iterator.next();
            System.out.println(entry.getKey() +":"+entry.getValue());
        }
    }
    
}
