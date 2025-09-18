import java.util.*;
/*Even Roll Number Filter 
Use Case: Filter and display only students with even roll numbers. 
Requirements: 
● Process list of roll numbers 
● Remove odd roll numbers 
● Display filtered results 
Sample Input: 
Roll numbers: 101, 102, 103, 104 
Expected Output: 
Even Roll Numbers: 102, 104  */
public class Question_20 {
    public static void main(String[] args){
        List<Integer> rollNumbers=Arrays.asList(101,102,103,104);
        List<Integer> evenRoll=new ArrayList<>();

        for(int r: rollNumbers){
            if(r%2==0){
                evenRoll.add(r);
            }

        }
        System.out.println("Even Roll Numbers: "+evenRoll);

    }
    
}
