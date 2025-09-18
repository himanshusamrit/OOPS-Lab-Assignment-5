import java.util.*;
/* Employee Salary Sorting 
Use Case: Sort employees by salary for payroll processing. 
Requirements: 
● Store employee objects 
● Sort by salary in ascending order 
● Display sorted employee list 
Sample Input: 
Employees: ("Amit", 50000), ("Priya", 60000), ("Rohan", 45000) 
Expected Output: 
Sorted by salary: Rohan:45000, Amit:50000, Priya:60000 */

class Employee{
    String name;
    int salary;

    Employee(String name, int salary){
        this.name=name;
        this.salary=salary;
    }
    public String toString(){
        return name+":"+salary;
        
    }
}
public class Question_27 {
    public static void main(String[] args){

        List<Employee> employees=new ArrayList<>();
        employees.add(new Employee("Amit",50000));
        employees.add(new Employee("Priya", 60000));
        employees.add(new Employee("Rohan", 45000));

        employees.sort(Comparator.comparingInt(e -> e.salary));

        System.out.print("Sorted by salary: ");
        boolean first = true;
        for (Employee emp : employees) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(emp);
            first = false;
        }
        


    }
    
}
