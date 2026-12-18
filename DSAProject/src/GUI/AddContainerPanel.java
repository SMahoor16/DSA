package GUI;

import java.awt.*;
import java.util.NoSuchElementException;
import javax.swing.*;
public class AddContainerPanel extends AddPanel{
    private JTextField capacityField = new JTextField();
    private CardLayout capacityErrors = new CardLayout();
    private JPanel capacityMessages = new JPanel(capacityErrors);

    private AutoCompleteField roomField;
    private final CardLayout roomErrors = new CardLayout();
    private final JPanel roomMessages = new JPanel(roomErrors);
    public AddContainerPanel(MainFrame navigator){
        super("Add a container:", navigator);
        roomField = new AutoCompleteField(navigator.getHousehold().roomTrie);
        capacityMessages.add(new JLabel("Must be a positive int."), "invalid");
        roomMessages.add(new JLabel("Room doesn't exist"), "nonexist");
        roomMessages.setVisible(false);
        capacityMessages.setVisible(false);
        addField("Capacity:", capacityField, capacityMessages);
        addField("Room:", roomField, roomMessages);
        end();
    }

    @Override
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
        if(capacity == null){
            hasError = true;
            capacityErrors.show(capacityMessages, "invalid");
            capacityMessages.setVisible(true);
        }
        if(hasError){
            errorLabel.setVisible(true);
            return;
        }
        try{
            house.addContainer(name, capacity, roomName);
        }
        catch(NoSuchElementException e){
            hasError = true;
            roomErrors.show(roomMessages, "nonexist");
            roomMessages.setVisible(true);
        }
        if(hasError){
            errorLabel.setVisible(true);
            return;
        }
        errorLabel.setVisible(false);
        System.out.println("Item added: " + name);
    }
}
