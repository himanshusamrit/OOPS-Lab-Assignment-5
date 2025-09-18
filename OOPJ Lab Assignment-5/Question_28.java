import java.util.*;
/* Department Employee Mapping 
Use Case: Organize employees by department for HR management. 
Requirements: 
● Map departments to employee lists 
● Group employees by department 
● Display departmental structure 
Sample Input: 
Department mapping: "IT" → ["Amit", "Rohan"], "HR" → ["Priya"] 
Expected Output: 
Department Structure: IT: Amit, Rohan; HR: Priya */
public class Question_28 {
    public static void main(String[] args){
        Map<String,List<String>> departmentMap=new LinkedHashMap<>();

         departmentMap.put("IT", Arrays.asList("Amit", "Rohan"));
        departmentMap.put("HR", Arrays.asList("Priya"));

        System.out.print("Department structure: ");
        boolean firstDept=true;

        for(Map.Entry<String, List<String>> entry : departmentMap.entrySet()){
            if (!firstDept) {
                System.out.print("; ");
            }
            System.out.print(entry.getKey() + ": " + String.join(", ", entry.getValue()));
            firstDept = false;
        }


        }
    }
    
