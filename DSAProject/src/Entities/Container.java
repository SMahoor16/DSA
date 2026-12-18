package Entities;
import java.util.*;
/** class for containers */
public class Container{
    public HashMap<String, Pair> itemMap = new HashMap<>();
    private String name;
    private int capacity;
    private int numberItems;
    private Room room;


   //Since Container is essentially just a hashmap,

   /** Creates a container with a name, capacity, and room. */
   Container(String name, int capacity, Room room){
        this.itemMap = new HashMap<>();
        this.capacity = capacity;
        this.name = name;
        this.numberItems = 0;
        this.room = room;
   }
   /** Creates a container with an item map and capacity. */
   public Container(HashMap<String, Pair> itemMap, int capacity){
        this.itemMap = itemMap;
        this.capacity = capacity;
   }

   //setters:
   /** Sets the name of this container. */
   public void setName(String name){
     this.name = name;
   }
   /** Sets the room this container is in. */
   public void setRoom(Room room){
     this.room = room;
   }
   /** changes capacity */
   public void setCapacity(int capacity){
     //UX change
     System.out.println("Are you sure you want to change container capacity");
     this.capacity = capacity;
   }

   /** adds item to this container */
   public void addItem(Item i, int added){
        if(added+numberItems>capacity){
          //change to UX message
          System.out.println("Error, this amount added would result in overflow");
          return;
        }
        else{
        addToMap(itemMap, i, added);
        numberItems+=added;

        //Code for Graph: container -> item (a set, so adding more of an item doesn't duplicate it)
        if(household()!=null){
          //adds the string of the item and its relationship to the graph
          household().graph.addEdge(HouseGraph.containerKey(this), HouseGraph.itemKey(i));
        }

        //update the parent room's itemMap, which updates the household's
        if(room!=null)
          room.itemAdded(i, added);
        }
   }
   /** removes item from this container, if it exists */
   public void deleteItem(Item i){
          if(!itemMap.containsKey(i.getName()))
            return;

          int removed = itemMap.get(i.getName()).amount;
          numberItems-= removed;
          itemMap.remove(i.getName());

          //Code for Graph: container -> item
          if(household()!=null){
            //removes the string of the item and its relationship from the graph
            household().graph.removeEdge(HouseGraph.containerKey(this), HouseGraph.itemKey(i));
          }

          if(room!=null)
            room.itemRemoved(i, removed);
   }
   /** Returns the amount of the given item in this container. */
   public int getItemAmount(Item i){
        return itemMap.get(i.getName()).amount;
   }
   /** Returns the item with the given name. */
   public Item getItem(String name){
        return itemMap.get(name).item;
   }
   /** Returns the room this container is in. */
   public Room getRoom(){
     return this.room;
   }
   //the household this container lives in, or null if not attached yet
   private Household household(){
     if(room==null){
       return null;
     }
     else{
       return room.getHousehold();
     }
   }
   /** Returns this container's name. */
   public String getName(){
     return this.name;
   }
   /** Returns this container's capacity. */
   public int getCapacity(){
     return this.capacity;
   }
   /** Returns the number of items in this container. */
   public int getNumberItems(){
     return this.numberItems;
   }


  //Universalvhelpers for keeping every itemMap in sync:

  /**adds to an existing Pair, or makes a new one if the item isn't in the map yet*/
  public static void addToMap(HashMap<String, Pair> map, Item i, int added){
    if(map.containsKey(i.getName())){
      map.get(i.getName()).amount+=added;
    }
    else{
      map.put(i.getName(), new Pair(i, added));
    }
  }
  /**subtracts from a Pair, and removes it once the amount hits 0*/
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
