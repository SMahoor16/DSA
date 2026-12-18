package Entities;
/** class for items */
public class Item{
    private String name;
    private double price;
    private String value;
    private int quantity;
    private Container container;

    /** Creates an item with a name, price, and quantity. */
    public Item(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    /*
    Construtctor with value, value will be 1-4 in method, and will represent:
        1: Low Value
        2: Low-Mid Value
        3: mid-high value
        4: High Value
     */
    /** Creates an item with its value and container. */
    Item(String name, double price, int quantity, int value, Container container){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.container = container;
        if(value==1)
            this.value = "Low Value";
        else if(value==2)
            this.value = "Low-Mid Value";
        else if(value==3)
            this.value = "Mid-High Value";
        else if(value==4)
            this.value = "High Value";
    }

    //getters:
    /** Returns this item's name. */
    public String getName(){
        return name;
    }
    /** Returns this item's quantity. */
    public int getQuantity(){
        return quantity;
    }
    /** Returns this item's value description. */
    public String getValue(){
        return value;
    }
    /** Returns this item's price. */
    public double getPrice(){
        return price;
    }
    /** Returns the container this item is in. */
    public Container getContainer(){
        return container;
    }
    /** Returns this item's value as a number from 1 to 4. */
    public int getIntValue(){

        if(value.equals("Low Value"))
            return 1;
        else if(value.equals("Low-Mid Value"))
           return 2;
        else if(value.equals("Mid-High Value"))
            return 3;
        else if(value.equals("High Value"))
            return 4;
        return 0;
    }

    //Setters:
    /** Sets this item's value description. */
    public void setValue(String value){
        if(!(value.equals("Low Value")||value.equals("Low-Mid Value")||value.equals("Mid-High Value")||value.equals("High Value"))){
            //change this to GUI message
            //I just used a dropdown
            System.out.println("Invalid Input");
        }
        else{
            this.value = value;
        }
    }
    /** Sets this item's quantity. */
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
   /** Sets this item's price. */
   public void setPrice(int price){
        this.price = price;
   }
   /** Sets this item's name. */
   public void setName(String name){
        this.name = name;
   }
   /** Sets this item's value using a number from 1 to 4. */
   public void setValue(int value){
       if(value==1)
           this.value = "Low Value";
       else if(value==2)
           this.value = "Low-Mid Value";
       else if(value==3)
           this.value = "Mid-High Value";
       else if(value==4)
           this.value = "High Value";
   }
}
