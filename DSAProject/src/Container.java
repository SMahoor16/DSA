import java.util.*;
public class Container{

    public HashMap<String, Pair> itemMap = new HashMap<>();
    private String name;
    private int capacity;
    private int numberItems;


   //Since Container is essentially just a hashmap,

   public Container(int capacity){
        this.itemMap = null;
        this.capacity = capacity;
        this.numberItems = 0;
   }
   public Container(HashMap<String, Pair> itemMap, int capacity){
        this.itemMap = itemMap;
        this.capacity = capacity;
   }

   //setters:
   public void setName(String name){
     this.name = name;
   }
   public void setCapacity(int capacity){
     //UX change
     System.out.println("Are you sure you want to change container capacity");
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
   public String getName(){
     return this.name;
   }
   public int getCapacity(){
     return this.capacity;
   }
   public int getNumberItems(){
     return this.numberItems;
   }
   /*
   Methods to add:
   double getPrice()
   Will return the sum of the prices of all contained objects

   int getAverageValue()
   Will return the average value of an object in the container in int notation (1-4). Truncated.
   */

}