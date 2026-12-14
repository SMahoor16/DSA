import java.util.*;
public class Household{

    //For Household:
    private String name;
    private int numberRooms;
    public HashMap<String, Room> roomMap = new HashMap<>();
    

    //From Room:
    public HashMap<String, Container> containerMap = new HashMap<>();
    private int numberContainers;
    
    //From Container
    public HashMap<String, Pair> itemMap = new HashMap<>();
    private int numberItems;


   

   public Household(int capacity){
        this.roomMap = null;
        this.itemMap = null;
        this.containerMap = null;
        this.capacity = capacity;
        this.numberItems = 0;
        this.numberContainers = 0;
   }
   public Household(HashMap<String, Room> roomMap){
        this.roomMap = roomMap;
        this.numberRooms = roomMap.size();
   }

   //setters:
   public void setName(String name){
     this.name = name;
   } 

   //behaviors for household
   public void addRoom(Room r){
        roomMap.put(r.getName(), r);
        roomMap+=1;
   }
   public void deleteRoom(Room r){
          numberRooms -= 1;
          roomMap.remove(c);
   }
   public Room getRoom(String name){
        return roomMap.get(name);
   }
   public int getNumberRooms(){
     return this.numberRooms;
   }
   



   //behaviors from room:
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