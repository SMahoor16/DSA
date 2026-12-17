package Entities;
import java.util.*;
public class Household{

    //For Household:
    private String name;
    public HouseGraph graph = new HouseGraph("Household");
    private int numberRooms;
    public HashMap<String, Room> roomMap = new HashMap<>();
    

    //From Room:
    public HashMap<String, Container> containerMap = new HashMap<>();
    private int numberContainers;
    
    //From Container
    public static HashMap<String, Pair> itemMap = new HashMap<>();
    private int numberItems;


   

   public Household(){
          this.roomMap = new HashMap<>();
          this.containerMap = new HashMap<>();
          this.itemMap = new HashMap<>();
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
        numberRooms+=1;
        r.setHousehold(this);
        //Code for Graph: household -> room, plus whatever the room already holds
        graph.addEdge(graph.getRoot(), HouseGraph.roomKey(r));
        
        //adds the string of the room and relationship to the graph
        for(Container c : r.containerMap.values()){
          String ck = HouseGraph.containerKey(c);
          graph.addEdge(HouseGraph.roomKey(r), ck);

          for(Pair p : c.itemMap.values()){
            graph.addEdge(ck, HouseGraph.itemKey(p.item));
          }
          
        }

        //count the items already in the room
        for(Pair p : r.itemMap.values()){
          itemAdded(p.item, p.amount);
        }
   }
   public void deleteRoom(Room r){
          if(!roomMap.containsKey(r.getName())){
            return;
          }

          numberRooms -= 1;
          roomMap.remove(r.getName());
          //Code for Graph: household -> room, plus everything the room holds
          //removes the string of the room and its relationships from the graph
          graph.removeSubtree(graph.getRoot(), HouseGraph.roomKey(r));
          r.setHousehold(null);

          //take the room's items one by one out of the global count
          for(Pair p : r.itemMap.values()){
            itemRemoved(p.item, p.amount);
          }
   }
   public Room getRoom(String name){
        return roomMap.get(name);
   }
   public int getNumberRooms(){
     return this.numberRooms;
   }
   



   //behaviors from room:
   public void addContainer(Container c){
        containerMap.put(c.getName(), c);
        numberContainers+=1;
   }
   public void deleteContainer(Container c){
          if(!containerMap.containsKey(c.getName())){
            return;
          }

          numberContainers -= 1;
          containerMap.remove(c.getName());
   }
   public Container getContainer(String name){
        return containerMap.get(name);
   }
   public int getNumberItems(){
     return this.numberItems;
   }


   //from container:
    public void addItem(Item i, int added){
        itemAdded(i, added);
   }
   public void deleteItem(Item i){
          for(Room r : roomMap.values()){
            r.deleteItem(i);
          }

          if(itemMap.containsKey(i.getName())){
            itemRemoved(i, itemMap.get(i.getName()).amount);
          }
   }
   public int getItemAmount(Item i){
        return itemMap.get(i.getName()).amount;
   }
   public Item getItem(String name){
        return itemMap.get(name).item;
   }
   


   //called by a room in this household when its items change
   public void itemAdded(Item i, int added){
        Container.addToMap(itemMap, i, added);
        numberItems+=added;
   }
   public void itemRemoved(Item i, int removed){
        Container.removeFromMap(itemMap, i, removed);
        numberItems-=removed;
   }

   /*
   Methods to add:
   double getPrice()
   Will return the sum of the prices of all contained objects

   int getAverageValue()
   Will return the average value of an object in the container in int notation (1-4). Truncated.
   */

}