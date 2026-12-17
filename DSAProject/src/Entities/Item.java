package Entities;
public class Item{
    private String name;
    private double price;
    private String value;
    private int quantity;
    private Container container;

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
    public String getName(){
        return name;
    }
    public int getQuantity(){
        return quantity;
    }
    public String getValue(){
        return value;
    }
    public double getPrice(){
        return price;
    }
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
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
   public void setPrice(int price){
        this.price = price;
   }
   public void setName(String name){
        this.name = name;
   }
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