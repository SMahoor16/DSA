import java.util.*;
public class Container{

    public static HashMap<String, Pair> itemMap = new HashMap<>();
    int capacity;
    int numberItems;


   //Since Container is essentially just a hashmap, it wont have getters, setters,

   public Container(int capacity){
        this.itemMap = null;
        this.capacity = capacity;
        this.numberItems = 0;
   }
   public Container(HashMap<String, Pair> itemMap, int capacity){
        this.itemMap = itemMap;
        this.capacity = capacity;
   }

   //behaviors:
   public void addItem(Item i, int added){
        if(added+numberItems>capacity){
          //change to UX message
          System.out.println("Error, this amount added would result in overflow");
          return;
        }
        else{
        itemMap.put(i.getName(), new Pair(i, itemMap.get(i.getName()).amount+added));
        numberItems+=added;
        }
   }
   public void deleteItem(Item i){
          numberItems-= itemMap.get(i.getName()).amount;
          itemMap.remove(i.getName());
   }
   public int getItemAmount(Item i){
        return itemMap.get(i.getName()).amount;
   }
   public Item getItem(String name){
        return itemMap.get(name).item;
   }


}