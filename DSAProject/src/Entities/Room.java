package Entities;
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
    private Household household;

   

   Room(String name, int capacity){
        this.name = name;
        this.itemMap = new HashMap<>();
        this.containerMap = new HashMap<>();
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
   public void setHousehold(Household h){
    this.household= h;
   }
   public void setCapacity(int capacity){
     //UX change
     System.out.println("Are you sure you want to change container capacity");
     this.capacity = capacity;
   }

   //behaviors specific to room:
   public void addContainer(Container c){
        if(1+numberContainers>capacity){
          //change to UX message
          System.out.println("Error, this amount added would result in overflow");
          return;
        }
        else{
        containerMap.put(c.getName(), c);
        numberContainers+=1;
        c.setRoom(this);
        //Code for Graph: room -> container, plus whatever the container already holds
        if(household!=null){
          String ck = HouseGraph.containerKey(c);
          household.graph.addEdge(HouseGraph.roomKey(this), ck);

          //adds the string of each item in the container and its relationship to the graph
          for(Pair p : c.itemMap.values()){
            household.graph.addEdge(ck, HouseGraph.itemKey(p.item));
          }

        }

        //count the items already in the container to add to the room
        for(Pair p : c.itemMap.values())
          itemAdded(p.item, p.amount);
        }
   }
   public void deleteContainer(Container c){
          if(!containerMap.containsKey(c.getName())){
            return;
          }

          numberContainers -= 1;
          containerMap.remove(c.getName());

          //Code for Graph: room -> container, plus everything the container holds
          if(household!=null){
            //removes the string of the container and its relationships from the graph
            household.graph.removeSubtree(HouseGraph.roomKey(this), HouseGraph.containerKey(c));
          }

          c.setRoom(null);

          //take the container's items out of this room's itemMap
          for(Pair p : c.itemMap.values()){
            itemRemoved(p.item, p.amount);
          }
   }
   public Household getHousehold(){
     return this.household;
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


   //from container, using helper methods:
    public void addItem(Item i, int added){
        itemAdded(i, added);
   }
   //a little different than in contianer
   public void deleteItem(Item i){
          for(Container c : containerMap.values()){
            c.deleteItem(i);
          }

          //for any not in a container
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



   //called by a container in this room when its items change
   public void itemAdded(Item i, int added){
        Container.addToMap(itemMap, i, added);
        numberItems+=added;
        if(household!=null){
          household.itemAdded(i, added);
        }
   }
   public void itemRemoved(Item i, int removed){
        Container.removeFromMap(itemMap, i, removed);
        numberItems-=removed;
        if(household!=null){
          household.itemRemoved(i, removed);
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