//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {

    //set up the pairs for Java usage, these will be the keys in our HashMaps

    


    public static HashMap<Pair, Integer> itemMap = new HashMap<>();

    public static void main(String[] args) {
        //Test for making an Item
        Pair newItem = new Pair(new Item("Pen", 1.50, 5,1));
        itemMap.put(newItem, 5000);
        System.out.println(itemMap.get(newItem));
    }

}

