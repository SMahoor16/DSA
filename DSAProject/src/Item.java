public class Item{
    private String name;

    public Item(){
        Main.itemMap.put(this, 1);

    }
    
    public String getName(){
        return name;
    }
}