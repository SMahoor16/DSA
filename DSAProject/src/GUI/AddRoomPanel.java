package GUI;

import Entities.*;
import java.awt.*;
import javax.swing.*;
public class AddRoomPanel extends AddPanel{
    private JTextField capacityField = new JTextField();
    private CardLayout capacityErrors = new CardLayout();
    private JPanel capacityMessages = new JPanel(capacityErrors);
    public AddRoomPanel(MainFrame navigator, Household house){
        super("Add a Room:", navigator, house);
        capacityMessages.add(new JLabel("Must be a positive int."), "invalid");
        capacityMessages.setVisible(false);
        addField("Capacity:", capacityField, capacityMessages);
        end();
    }

    @Override
    protected void add(){
        nameMessages.setVisible(false);
        capacityMessages.setVisible(false);
        boolean hasError = false;
        String name = nameField.getText().trim();
        Integer capacity = parsePositiveInt(capacityField.getText().trim());
        if(name.isEmpty()){
            hasError = true;
            nameErrors.show(nameMessages, "empty");
            nameMessages.setVisible(true);
        }
        if(capacity == null){
            hasError = true;
            capacityErrors.show(capacityMessages, "invalid");
            capacityMessages.setVisible(true);
        }
        if(hasError){
            errorLabel.setVisible(true);
            return;
        }
        Room room = new Room(name, 10);
        System.out.println("Item added: " + room.getName());
    }
}
