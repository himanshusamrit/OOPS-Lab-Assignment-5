import java.util.*;
/*Student Record System 
Use Case: Maintain student records with name and grade information. 
Requirements: 
● Create Student objects with name and grade 
● Store in a collection 
● Display student records 
Sample Input: 
Students: Student("Amit", "A"), Student("Priya", "B") 
Expected Output: 
Student Records: Amit:A, Priya:B */
class Student{
    String name;
    String grade;

    Student(String name, String grade){
        this.name=name;
        this.grade=grade;
    }
    @Override
    public String toString(){
        return name+":"+grade;
    }
}
public class Question_29 {
    public static void main(String[] args){
        List<Student> students = new ArrayList<>();
        students.add(new Student("Amit", "A"));
        students.add(new Student("Priya", "B"));

        System.out.print("Student records: ");
        boolean first=true;
        for(Student s : students){
            if(!first){
                System.out.print(", ");
            }
            System.out.println(s);
            first=false;
        }
    }
    
}
