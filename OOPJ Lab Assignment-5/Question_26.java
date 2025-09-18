import java.util.*;
/*Employee Management System 
Use Case: Manage employee information including name and salary. 
Requirements: 
● Create Employee objects with name and salary 
● Store employees in a collection 
● Display employee information 
Sample Input: 
Employees: Employee("Amit", 50000), Employee("Priya", 60000) 
Expected Output: 
Employee List: Amit:50000, Priya:60000 */

class Employee{
    String name;
    int salary;

    Employee(String name, int salary){
        this.name=name;
        this.salary=salary;
    }
    @Override
    public String toString(){
        return name+":"+salary;
    }
}
public class Question_26 {
    public static void main(String[] args){
        List<Employee> employees=new ArrayList<>();

        employees.add(new Employee("Amit", 50000));
         employees.add(new Employee("Priya", 60000));

        System.out.print("Employee List: ");
        for (int i = 0; i < employees.size(); i++) {
            System.out.print(employees.get(i));
            if (i < employees.size() - 1) {
                System.out.print(", ");
            }
        }

    }
    
}
