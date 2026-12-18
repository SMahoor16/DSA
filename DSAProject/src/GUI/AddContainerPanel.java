package GUI;

import Entities.*;
import java.awt.*;
import javax.swing.*;
/** Screen for adding containers */
public class AddContainerPanel extends AddPanel{
    protected JTextField capacityField = new JTextField();
    protected CardLayout capacityErrors = new CardLayout();
    protected JPanel capacityMessages = new JPanel(capacityErrors);

    protected AutoCompleteField roomField;
    protected final CardLayout roomErrors = new CardLayout();
    protected final JPanel roomMessages = new JPanel(roomErrors);
    /** Creates a panel for adding a container. */
    public AddContainerPanel(MainFrame navigator, String title){
        super("Add a container:", navigator);
        roomField = new AutoCompleteField(navigator.getHousehold().roomTrie);
        capacityMessages.add(new JLabel("Must be a positive int."), "invalid");
        roomMessages.add(new JLabel("Room doesn't exist"), "nonexist");
        roomMessages.add(new JLabel("Room Overflow: Room Capacity reached"), "overflow");
        roomMessages.setVisible(false);
        capacityMessages.setVisible(false);
        addField("Capacity:", capacityField, capacityMessages);
        addField("Room:", roomField, roomMessages);
        end();
    }

    @Override
    /**override for parent method void add() */
    protected void add(){
        nameMessages.setVisible(false);
        capacityMessages.setVisible(false);
        roomMessages.setVisible(false);
        boolean hasError = false;
        String name = nameField.getText().trim();
        Integer capacity = parsePositiveInt(capacityField.getText().trim());
        String roomName = ((String)roomField.getEditor().getItem()).trim();
        if(name.isEmpty()){
            hasError = true;
            nameErrors.show(nameMessages, "empty");
            nameMessages.setVisible(true);
        }
        Entities.Container i = house.containerMap.get(name);
        if(i != null){
            nameMessages.setVisible(true);
            nameErrors.show(nameMessages, "dupe");
            hasError = true;
        }
        if(capacity == null){
            hasError = true;
            capacityErrors.show(capacityMessages, "invalid");
            capacityMessages.setVisible(true);
        }
        Room r = house.getRoom(roomName);
        if(r == null){
            hasError = true;
            roomErrors.show(roomMessages, "nonexist");
            roomMessages.setVisible(true);
        }
        else if(r.getCapacity() <= r.getNumberContainers()){
            hasError = true;
            roomErrors.show(roomMessages, "overflow");
            roomMessages.setVisible(true);
        }
        if(hasError){
            errorLabel.setVisible(true);
            return;
        }
        house.addContainer(name, capacity, roomName);
        errorLabel.setVisible(false);
        System.out.println("Container added: " + name);
    }
}
