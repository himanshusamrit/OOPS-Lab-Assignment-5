import java.util.*;
/*Course Registration System 
Use Case: A student registers for courses, ensuring no duplicate course codes. 
Requirements: 
● Register for courses using course codes 
● Prevent duplicate registrations 
● Display registered courses 
Sample Input: 
Course codes: "CS101", "MA101", "CS101" 
Expected Output: 
Registered Courses: CS101, MA101 */
public class Question_8 {

    public static void main(String[] ags){
        Scanner sc=new Scanner(System.in);
        Set<String> Courses=new LinkedHashSet<>();

        System.out.println("Enter a Course Code: ");
        String input=sc.nextLine();

        String[] courses=input.split("\\s+");
        for(String c : courses){
            Courses.add(c);
        }
        System.out.println("Register Cources: "+String.join(", ",Courses));
        
    }
    
}
