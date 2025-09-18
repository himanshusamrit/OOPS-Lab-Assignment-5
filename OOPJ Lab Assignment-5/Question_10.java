import java.util.*;
/*Electronic Voting System 
Use Case: Track unique voters in an election system to prevent duplicate voting. 
Requirements: 
● Record voter IDs 
● Ensure one vote per voter 
● Count total unique voters 
Sample Input: 
Voter IDs: 201, 202, 203, 202 
Expected Output: 
Total voters: 3 */
public class Question_10 {
    public static void main(String[] args){
        Set<Integer> Voters=new LinkedHashSet<>();

        int voterId[]={ 201, 202, 203, 202};

        for(Integer i: voterId){
            Voters.add(i);
        }
        System.out.println("Total Voters: "+Voters.size());

    }
    
}
