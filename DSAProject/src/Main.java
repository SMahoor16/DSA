//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {

    

    public static HashMap<String, Item> itemMap = new HashMap<>();

    public static void main(String[] args) {
        //Test for making an Item
        Item newItem = new Item("Pen", 1.5, 5,1);

        System.out.println(itemMap.get("Pen").getPrice());
    }

}

