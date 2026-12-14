import java.util.*;
public class Room{

    //For Room:
    public HashMap<String, Container> containerMap = new HashMap<>();
    private String name;
    private int capacity;
    private int numberContainers;
    //From Container
    public HashMap<String, Pair> itemMap = new HashMap<>();
    private int numberItems;


   

   public Room(int capacity){
        this.itemMap = null;
        this.containerMap = null;
        this.capacity = capacity;
        this.numberItems = 0;
        this.numberContainers = 0;
   }
   public Room(HashMap<String, Container> containerMap, int capacity){
        this.containerMap = containerMap;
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

   //behaviors specific to room:
   public void addContainer(Container c, int added){
        if(added+numberContainers>capacity){
          //change to UX message
          System.out.println("Error, this amount added would result in overflow");
          return;
        }
        else{
        containerMap.put(c.getName(), c);
        numberContainers+=added;
        }
   }
   public void deleteContainer(Container c){
          numberContainers -= 1;
          containerMap.remove(c);
   }
   public Container getContainer(String name){
        return containerMap.get(name);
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


   //from container:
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
   

   /*
   Methods to add:
   double getPrice()
   Will return the sum of the prices of all contained objects

   int getAverageValue()
   Will return the average value of an object in the container in int notation (1-4). Truncated.
   */

}