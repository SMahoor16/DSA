package Entities;
import GUI.AutoComplete;
import java.util.*;
/** class representing household, sort of manager class */
public class Household{

    //For Household:
     private String name;
     public HouseGraph graph = new HouseGraph("Household");
     public int numberRooms;
     public HashMap<String, Room> roomMap = new HashMap<>();
     public AutoComplete roomTrie;

     //From Room:
     public HashMap<String, Container> containerMap = new HashMap<>();
     private int numberContainers;
     public AutoComplete containerTrie;
     //From Container
     public static HashMap<String, Pair> itemMap = new HashMap<>();
     private int numberItems;
     public AutoComplete itemTrie;

   

   /** Creates an empty household. */
   public Household(){
          this.roomMap = new HashMap<>();
          roomTrie = new AutoComplete(new HashSet<>(roomMap.keySet()));
          this.containerMap = new HashMap<>();
          containerTrie = new AutoComplete(new HashSet<>(containerMap.keySet()));
          this.itemMap = new HashMap<>();
          itemTrie = new AutoComplete(new HashSet<>(itemMap.keySet()));
          this.numberItems = 0;
          this.numberContainers = 0;
   }
   /** Creates a household with the given room map. */
   public Household(HashMap<String, Room> roomMap){
        this.roomMap = roomMap;
        this.numberRooms = roomMap.size();
   }

   //setters:
   /** Sets the name of this household. */
   public void setName(String name){
     this.name = name;
   } 

  /** adds a room to this household */
   public void addRoom(Room r){
        roomMap.put(r.getName(), r);
        numberRooms+=1;
        roomTrie.addEntry(r.getName());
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
   /**  Room Factory */
   public void addRoom(String name, int capacity){
      Room r = new Room(name, capacity);
      r.setHousehold(this);
      roomMap.put(name, r);
      roomTrie.addEntry(r.getName());
      System.out.println(roomTrie.buildWords(""));
      numberRooms++;
   }
   /** removes a room */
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
   /** Returns the room with the given name. */
   public Room getRoom(String name){
        return roomMap.get(name);
   }
   /** Returns the number of rooms in this household. */
   public int getNumberRooms(){
     return this.numberRooms;
   }
   



   /** adds a container to this household  */
   public void addContainer(Container c){
        containerMap.put(c.getName(), c);
        numberContainers+=1;
   }
  /** container factory */
   public void addContainer(String name, int capacity, String roomName){
      Room r = roomMap.get(roomName);
      if(r == null) throw new NoSuchElementException();
      Container c = new Container(name, capacity, r);
      r.addContainer(c);
      containerMap.put(c.getName(),c);
      containerTrie.addEntry(name);
      numberContainers++;
   }
   /** removes container */
   public void deleteContainer(Container c){
          if(!containerMap.containsKey(c.getName())){
            return;
          }

          numberContainers -= 1;
          containerMap.remove(c.getName());
   }
   /** Returns the container with the given name. */
   public Container getContainer(String name){
        return containerMap.get(name);
   }
   /** Returns the number of items in this household. */
   public int getNumberItems(){
     return this.numberItems;
   }


   /** adds item to this household */
    public void addItem(Item i, int added){
        itemAdded(i, added);
   }
   /** item factory */
    public void addItem(String name, double price, int quantity, int value, String containerName){
      Container container = containerMap.get(containerName);
      if(container == null) throw new NoSuchElementException();
      Item i = new Item(name, price, value, quantity, container);
      container.addItem(i, quantity);
      itemAdded(i, quantity);
      itemTrie.addEntry(name);
    }
    /** removes item from this household */
   public void deleteItem(Item i){
          for(Room r : roomMap.values()){
            r.deleteItem(i);
          }

          if(itemMap.containsKey(i.getName())){
            itemRemoved(i, itemMap.get(i.getName()).amount);
          }
   }
   /** Returns the amount of the given item in this household. */
   public int getItemAmount(Item i){
        return itemMap.get(i.getName()).amount;
   }
   /** Returns the item with the given name. */
   public Item getItem(String name){
        return itemMap.get(name).item;
   }
   


   /**called by a room in this household when its items change */
   public void itemAdded(Item i, int added){
        Container.addToMap(itemMap, i, added);
        numberItems+=added;
   }
   /**called by room in this household when its items change */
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
