import java.util.*;
/*  Batch Merger System 
Use Case: Merge student lists from morning and evening batches, removing duplicates. 
Requirements: 
● Combine two student lists 
● Remove duplicate students 
● Maintain unique student list 
Sample Input: 
Morning batch: "Amit", "Priya" 
Evening batch: "Rohan", "Priya" 
Expected Output: 
Combined batches: Amit, Priya, Rohan */
public class Question_18 {
    public static void main(String[] args){
        List<String> morningBatch=Arrays.asList("Amit", "Priya");
         List<String> eveningBatch=Arrays.asList("Rohan", "Priya");

         Set<String> combined=new LinkedHashSet<>();
         combined.addAll(morningBatch);
         combined.addAll(eveningBatch);

         System.out.println("Combined batches: "+String.join(", ",combined));
    }
    
}
