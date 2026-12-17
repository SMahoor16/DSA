package GUI;

import Entities.*;
public class AddContainerPanel extends AddPanel{
    public AddContainerPanel(){
        super("Add a container");
        end();
    }

    @Override
    protected void add(){
        String name = nameField.getText();
        Container container = new Container(name, 10);
        //Household.containerMap.put(name, container );
        System.out.println("Item added: " + container.getName());
    }
}
