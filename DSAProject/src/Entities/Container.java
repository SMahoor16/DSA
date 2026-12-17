package Entities;
import java.util.*;
public class Container{

    public HashMap<String, Pair> itemMap = new HashMap<>();
    private String name;
    private int capacity;
    private int numberItems;
    private Room room;


   //Since Container is essentially just a hashmap,

   Container(String name, int capacity, Room room){
        this.itemMap = new HashMap<>();
        this.capacity = capacity;
        this.name = name;
        this.numberItems = 0;
        this.room = room;
   }
   public Container(HashMap<String, Pair> itemMap, int capacity){
        this.itemMap = itemMap;
        this.capacity = capacity;
   }

   //setters:
   public void setName(String name){
     this.name = name;
   }
   public void setRoom(Room room){
     this.room = room;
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
        addToMap(itemMap, i, added);
        numberItems+=added;

        //update the parent room's itemMap, which updates the household's
        if(room!=null)
          room.itemAdded(i, added);
        }
   }
   public void deleteItem(Item i){
          if(!itemMap.containsKey(i.getName()))
            return;
          int removed = itemMap.get(i.getName()).amount;
          numberItems-= removed;
          itemMap.remove(i.getName());
          if(room!=null)
            room.itemRemoved(i, removed);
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


  //Universalvhelpers for keeping every itemMap in sync:

  //adds to an existing Pair, or makes a new one if the item isn't in the map yet
  public static void addToMap(HashMap<String, Pair> map, Item i, int added){
    if(map.containsKey(i.getName())){
      map.get(i.getName()).amount+=added;
    }
    else{
      map.put(i.getName(), new Pair(i, added));
    }
  }
  //subtracts from a Pair, and removes it once the amount hits 0
  public static void removeFromMap(HashMap<String, Pair> map, Item i, int removed){
    if(!map.containsKey(i.getName())){
      return;
    }
    Pair p = map.get(i.getName());
    p.amount-=removed;
    if(p.amount<=0){
      map.remove(i.getName());
    }
   }




   /*
   Methods to add:
   double getPrice()
   Will return the sum of the prices of all contained objects

   int getAverageValue()
   Will return the average value of an object in the container in int notation (1-4). Truncated.
   */

}