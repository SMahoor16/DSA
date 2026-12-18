package Entities;
/** class storing an item and its local quantity */
public class Pair {
    public int amount;
    public Item item;

    /** Creates a pair with an item and its amount. */
    public Pair(Item i, int a){
        this.item = i;
        amount =a;
    }

}
