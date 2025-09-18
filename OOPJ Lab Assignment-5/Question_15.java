import java.util.*;
/* Library Book Inventory 
Use Case: Track available copies of books in a library system. 
Requirements: 
● Map book titles to available copies 
● Update copies when books are borrowed 
● Display current inventory 
Sample Input: 
Initial inventory: "Java" → 3, "Python" → 5 
Borrow: "Java" (1 copy) 
Expected Output: 
Current inventory: Java:2, Python:5 */
public class Question_15 {
    public static void main(String[] args) {
    Map<String, Integer> inventory = new HashMap<>();
       
    inventory.put("Java", 3);
    inventory.put("Python", 5);

        String borrowedBook = "Java";
        if (inventory.containsKey(borrowedBook)) {
            int currentCopies = inventory.get(borrowedBook);
            if (currentCopies > 0) {
                inventory.put(borrowedBook, currentCopies - 1);
            } else {
                System.out.println("No copies available for " + borrowedBook);
            }
        }

        System.out.print("Current inventory: ");
        int count = 0;
        int total = inventory.size();

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.print(entry.getKey() + ":" + entry.getValue());
            count++;
            if (count < total) {
                System.out.print(", ");
            }
        }
    }
    
}
