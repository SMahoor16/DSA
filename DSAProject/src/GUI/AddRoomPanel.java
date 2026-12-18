package GUI;

import java.awt.*;
import javax.swing.*;
/** screen for adding a room */
public class AddRoomPanel extends AddPanel{
    private JTextField capacityField = new JTextField();
    private CardLayout capacityErrors = new CardLayout();
    private JPanel capacityMessages = new JPanel(capacityErrors);
    /** Creates a panel for adding a room. */
    public AddRoomPanel(MainFrame navigator){
        super("Add a Room:", navigator);
        capacityMessages.add(new JLabel("Must be a positive int."), "invalid");
        capacityMessages.setVisible(false);
        addField("Capacity:", capacityField, capacityMessages);
        end();
    }

    @Override
    /** override for add function of AddPanel */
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
        house.addRoom(name, capacity);
        System.out.println("Room added: " + name);
    }
}
