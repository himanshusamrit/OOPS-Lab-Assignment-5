import java.util.*;
/*Grade Distribution Counter 
Use Case: Analyze the distribution of grades in a class. 
Requirements: 
● Count frequency of each grade 
● Display grade distribution 
● Handle multiple occurrences 
Sample Input: 
Grades: ["A", "B", "A", "C", "B", "A"] 
Expected Output: 
Grade Distribution: A=3, B=2, C=1 */
public class Question_17 {
    public static void main(String[] args) {
        List<String> grades=Arrays.asList("A", "B", "A", "C", "B", "A");

        Map<String,Integer> gradeCount=new HashMap<>();

        for (String g : grades) {
            gradeCount.put(g, gradeCount.getOrDefault(g, 0) + 1);
        }

        System.out.println("Grade Distribution:");
        for (Map.Entry<String, Integer> entry : gradeCount.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }

        
    }
    
}
