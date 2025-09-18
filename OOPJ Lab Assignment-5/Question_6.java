import java.util.*;
/*Unique Roll Number Validator 
Use Case: A registration system must ensure no duplicate roll numbers are assigned. 
Requirements: 
● Accept roll numbers for registration 
● Automatically remove duplicates 
● Display unique roll numbers 
Sample Input: 
Roll numbers: 101, 102, 101, 103 
Expected Output: 
Unique Roll Numbers: 101, 102, 103  */
public class Question_6 {
    public static void main(String[] args){
        Set<Integer> rollNumbers=new LinkedHashSet<>();

        int search[]={101,102,101,103};
        for(Integer i: search){
            rollNumbers.add(i);
        }
        System.out.println("Unique Roll Numbers: "+rollNumbers);


}    
}
