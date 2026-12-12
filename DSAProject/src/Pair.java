public class Pair {
    String name;
    Item pairItem;

    //Constructor:
    public Pair(Item i){
        this.pairItem = i;
        name = i.getName();
    }

}
