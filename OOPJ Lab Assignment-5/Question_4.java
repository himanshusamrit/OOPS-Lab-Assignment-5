import java.util.*;
/*Grocery Shopping List 
Use Case: A person maintains a grocery list and removes items as they purchase them. 
Requirements: 
● Add items to grocery list 
● Remove purchased items 
● Display remaining items 
Sample Input: 
Add items: "Milk", "Eggs", "Bread" 
Purchase: "Milk" 
Expected Output: 
Items to buy: Eggs, Bread  */
public class Question_4 {
    public static void main(String[] args){
        List<String> grocery=new ArrayList<>();
        grocery.add("Milk");
        grocery.add("Egg");
        grocery.add("Bread");

        grocery.remove("Milk");

        System.out.println("Items to buy: "+String.join(", ",grocery));
    }
    
}
