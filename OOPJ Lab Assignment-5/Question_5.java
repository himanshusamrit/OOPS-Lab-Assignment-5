import java.util.*;
/*Recent Search History 
Use Case: A search application maintains the last 5 searches, removing the oldest when the limit is 
exceeded. 
Requirements: 
● Store recent searches (maximum 5) 
● Remove oldest search when limit exceeded 
● Maintain insertion order 
Sample Input: 
Searches: "Java", "Python", "C++", "DSA", "OOP", "Spring" 
Expected Output: 
Recent searches: Python, C++, DSA, OOP, Spring  */
public class Question_5 {
    public static void main(String[] args){
        Queue<String> applications=new LinkedList<>();
        int LIMIT=5;
        String[] searches={"Java", "Python", "C++", "DSA", "OOP", "Spring"};

        for(String s : searches){
            if(applications.size()==LIMIT){
                applications.poll();
            }
            applications.add(s);
        }
        System.out.println("Recent searches: "+String.join(", ",applications));
    }

    
}
