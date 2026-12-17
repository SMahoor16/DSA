package Entities;
import java.util.*;
public class HouseGraph{

    //Adjacency list: each node maps to the set of its children
    //Household -> Rooms -> Containers -> Items
    private HashMap<String, HashSet<String>> adjacencyList = new HashMap<>();
    private String root;


    public HouseGraph(String root){
        this.root = root;
        this.adjacencyList = new HashMap<>();
        adjacencyList.put(root, new HashSet<>());
    }

    //getters:
    public String getRoot(){
        return root;
    }
    public HashSet<String> getChildren(String node){
        if(adjacencyList.containsKey(node)){
            return adjacencyList.get(node);
        }
        else{
            return new HashSet<>();
        }
    }


    //Keys for each node, so a "Drawer" in two different rooms doesn't collide
    public static String roomKey(Room r){
        return "Room:" + r.getName();
    }
    public static String containerKey(Container c){
        String roomName;
        if(c.getRoom() == null){
            roomName = "?";
        }
        else{
            roomName = c.getRoom().getName();
        }
        return "Container:" + roomName + "/" + c.getName();
    }
    public static String itemKey(Item i){
        return "Item:" + i.getName();
    }


    //behaviors:
    public void addEdge(String parent, String child){
        //make the parent and child nodes if they aren't in the graph yet
        if(!adjacencyList.containsKey(parent)){
            adjacencyList.put(parent, new HashSet<>());
        }
        if(!adjacencyList.containsKey(child)){
            adjacencyList.put(child, new HashSet<>());
        }
        //a set, so adding the same child twice doesn't make a duplicate edge
        adjacencyList.get(parent).add(child);
    }
    public void removeEdge(String parent, String child){
        if(!adjacencyList.containsKey(parent)){
            return;
        }
        adjacencyList.get(parent).remove(child);
    }

    //removes a node and everything below it (used when a room or container is deleted)
    public void removeSubtree(String parent, String node){
        removeEdge(parent, node);

        //copy the children first, since we change the set while looping
        ArrayList<String> children = new ArrayList<>(getChildren(node));
        for(String child : children){
            removeSubtree(node, child);
        }

        //only remove the node itself if no other node still points to it
        if(!isReferenced(node)){
            adjacencyList.remove(node);
        }
    }

    //checks if any node still has this node as a child
    private boolean isReferenced(String node){
        for(HashSet<String> children : adjacencyList.values()){
            if(children.contains(node)){
                return true;
            }
        }
        return false;
    }


    //printing:

    //prints the raw adjacency list
    public void printAdjacencyList(){
        for(String node : adjacencyList.keySet()){
            System.out.println(node + " -> " + adjacencyList.get(node));
        }
    }

    //prints an indented tree starting at the household
    public void printTree(){
        printTree(root, 0);
    }
    private void printTree(String node, int depth){
        String indent = "";
        for(int i = 0; i < depth; i++){
            indent += "  ";
        }
        System.out.println(indent + node);

        for(String child : getChildren(node)){
            printTree(child, depth + 1);
        }
    }

}