package GUI;
import javax.swing.*;
import Entities.Item;
/**
 * Screen for adding items
 */
public class AddItemPanel extends AddPanel{

    @Override
    protected void add(){
        String name = nameField.getText();
        if(name == null|| name.equals("")){
            add(new JLabel("Please enter a name."));
            return;
        }
        Item item = new Item(name, 0, 0);
        System.out.println("Item added: " + item.getName());
    }
}