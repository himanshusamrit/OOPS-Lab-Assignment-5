import java.util.*;
class Student implements Comparable<Student> {
    int rollNo;
    String name;
    String department;
    double cgpa;

    Student(int rollNo, String name, String department, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    @Override
    public int compareTo(Student other) {
        // Sort by CGPA (descending for merit list)
        return Double.compare(other.cgpa, this.cgpa);
    }

    @Override
    public String toString() {
        return name + "(" + cgpa + ")";
    }
}

public class UniversityManagementSystem {
    public static void main(String[] args) {
        // Sample Data
        Student s1 = new Student(101, "Amit", "CS", 8.5);
        Student s2 = new Student(102, "Priya", "Math", 9.2);
        Student s3 = new Student(103, "Rohan", "CS", 7.8);
        Student s4 = new Student(104, "Sneha", "Physics", 4.5);

        // 1. Registration List (ArrayList)
        List<Student> registrationList = new ArrayList<>(Arrays.asList(s1, s2, s3, s4));
        System.out.print("Registration Order: ");
        for (Student s : registrationList) {
            System.out.print(s.name + " ");
        }
        System.out.println("\n");

        // 2. Merit List (Comparable)
        List<Student> meritList = new ArrayList<>(registrationList);
        Collections.sort(meritList);
        System.out.println("Merit List: " + meritList);

        // 3. Alphabetical List (Comparator)
        List<Student> alphabeticalList = new ArrayList<>(registrationList);
        alphabeticalList.sort(Comparator.comparing(stu -> stu.name));
        System.out.print("Alphabetical: ");
        for (Student s : alphabeticalList) {
            System.out.print(s.name + " ");
        }
        System.out.println("\n");

        // 4. Department Grouping (HashMap)
        Map<String, List<Student>> departmentMap = new HashMap<>();
        for (Student s : registrationList) {
            departmentMap.computeIfAbsent(s.department, k -> new ArrayList<>()).add(s);
        }
        System.out.println("Department Groups:");
        for (String dept : departmentMap.keySet()) {
            System.out.print(dept + ": ");
            List<String> names = new ArrayList<>();
            for (Student s : departmentMap.get(dept)) {
                names.add(s.name);
            }
            System.out.println(names);
        }
        System.out.println();

        // 5. Unique Names (HashSet)
        Set<String> uniqueNames = new HashSet<>();
        for (Student s : registrationList) {
            uniqueNames.add(s.name);
        }
        System.out.println("Unique Names: " + uniqueNames + "\n");

        // 6. Roll Number Sorting (TreeSet)
        TreeSet<Student> rollSorted = new TreeSet<>(Comparator.comparingInt(stu -> stu.rollNo));
        rollSorted.addAll(registrationList);
        System.out.print("Roll Number Sorted: ");
        for (Student s : rollSorted) {
            System.out.print(s.rollNo + "-" + s.name + " ");
        }
        System.out.println("\n");

        // 7. Performance Filter (Iterator)
        Iterator<Student> it = registrationList.iterator();
        while (it.hasNext()) {
            if (it.next().cgpa < 5.0) {
                it.remove();
            }
        }
        System.out.print("After Filter (CGPA >= 5.0): ");
        for (Student s : registrationList) {
            System.out.print(s.name + " ");
        }
        System.out.println("\n");

        // 8. Recent Registrations (Stack)
        Stack<Student> stack = new Stack<>();
        stack.push(s1);
        stack.push(s2);
        stack.push(s3);
        stack.push(s4);
        System.out.println("Recent Registration (Top of Stack): " + stack.peek() + "\n");

        // 9. Scholarship Queue (FIFO Queue)
        Queue<Student> scholarshipQueue = new LinkedList<>();
        scholarshipQueue.add(s1);
        scholarshipQueue.add(s2);
        System.out.println("Scholarship Queue: " + scholarshipQueue);
        System.out.println("Processing (FIFO): " + scholarshipQueue.poll());
        System.out.println("Remaining Queue: " + scholarshipQueue + "\n");

        // 10. Hostel Applications (LinkedList)
        LinkedList<Integer> hostelQueue = new LinkedList<>();
        // Regular applicant
        hostelQueue.addLast(105);
        System.out.println("Add regular(105): " + hostelQueue);
        // Priority applicant
        hostelQueue.addFirst(101);
        System.out.println("Add priority(101): " + hostelQueue);
        // Remove front (allocation)
        hostelQueue.removeFirst();
        System.out.println("Remove front: " + hostelQueue);
    }
}