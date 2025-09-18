import java.util.*;
/*Grade-Based Student Filter 
Use Case: Filter students based on minimum grade requirements. 
Requirements: 
● Store student objects with grades 
● Remove students below grade B 
● Display filtered results 
Sample Input: 
Students: ("Amit", "A"), ("Priya", "C"), ("Rohan", "B") 
Filter: Grade >= B 
Expected Output: 
Qualified Students: Amit:A, Rohan:B */
class Student{
    String name;
    String grade;

    Student(String name, String grade){
        this.name=name;
        this.grade=grade;
    }

    public String toString(){
        return name+":"+grade;
    }
}
public class Question_30 {
    public static void main(String[] args) {
        List<Student> students=new ArrayList<>();
        students.add(new Student("Amit", "A"));
        students.add(new Student("Priya", "C"));
        students.add(new Student("Rohan", "B"));

        List<String> allowedGrades = Arrays.asList("A", "B");
        List<Student> qualified = new ArrayList<>();
        for (Student s : students) {
            if (allowedGrades.contains(s.grade)) {
                qualified.add(s);
            }
        }

        System.out.print("Qualified Students: ");
        boolean first = true;
        for (Student s : qualified) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(s);
            first = false;
        }

        
    }
    
}
