package GUI;

import Entities.*;
import java.awt.*;
import javax.swing.*;
/** Form for creating an item with all of its values. */
public class AddItemPanel extends AddPanel {
    private final JTextField priceField = new JTextField(18);
    private final CardLayout priceErrors = new CardLayout();
    private JPanel priceMessages = new JPanel(priceErrors);

    private final JTextField quantityField = new JTextField(18);
    private final CardLayout quantityErrors = new CardLayout();
    private JPanel quantityMessages = new JPanel(quantityErrors);

    private final JComboBox<String> valueField = new JComboBox<>(new String[] {
        "Low Value", "Low-Mid Value", "Mid-High Value", "High Value"
    });
    private final CardLayout valueErrors = new CardLayout();
    private JPanel valueMessages = new JPanel(valueErrors);

    private AutoCompleteField containerField;
    private final CardLayout containerErrors = new CardLayout();
    private final JPanel containerMessages = new JPanel(containerErrors);

    /** Creates a panel for adding an item. */
    public AddItemPanel(MainFrame navigator) {
        super("Add an item:", navigator);
        containerField = new AutoCompleteField(navigator.getHousehold().containerTrie);
        priceMessages.add(new JLabel("Must be nonnegative num."), "invalid");
        quantityMessages.add(new JLabel("Must be positive int."), "invalid");
        containerMessages.add(new JLabel("Container doesn't exist"), "nonexist");
        containerMessages.add(new JLabel("Container overflow: this container is full"), "overflow");
        priceMessages.setVisible(false);
        quantityMessages.setVisible(false);
        containerMessages.setVisible(false);
        addField("Price:", priceField, priceMessages);
        addField("Quantity:", quantityField, quantityMessages);
        addField("Value:", valueField, valueMessages);
        addField("Container:", containerField, containerMessages);
        end();
    }

    @Override
    /**override of AddPanel method void add() */
    protected void add() {
        priceMessages.setVisible(false);
        nameMessages.setVisible(false);
        quantityMessages.setVisible(false);
        valueMessages.setVisible(false);
        containerMessages.setVisible(false);
        boolean hasError = false;
        String name = nameField.getText().trim();
        Double price = parseNonnegativeDouble(priceField.getText().trim());
        Integer quantity =  parsePositiveInt(quantityField.getText().trim());
        String containerName = ((String)containerField.getEditor().getItem()).trim();
        if(name.isEmpty()){
            nameMessages.setVisible(true);
            nameErrors.show(nameMessages, "empty");
            hasError = true;
        }
        Pair i = Household.itemMap.get(name);
        if(i == null){
            nameMessages.setVisible(true);
            nameErrors.show(nameMessages, "dupe");
            hasError = true;
        }
        int value = valueField.getSelectedIndex() + 1;

        if (price == null) {
            priceMessages.setVisible(true);
            priceErrors.show(priceMessages, "invalid");
            hasError = true;
        }
        if(quantity == null){
            quantityMessages.setVisible(true);
            quantityErrors.show(quantityMessages, "invalid");
            hasError = true;
        }
        Entities.Container c = house.getContainer(containerName);
        if(c == null){
            hasError = true;
            containerErrors.show(containerMessages, "nonexist");
            containerMessages.setVisible(true);
        }
        else if(c.getCapacity() <= c.getNumberItems()){
            hasError = true;
            containerErrors.show(containerMessages, "overflow");
            containerMessages.setVisible(true);
        }
        if(hasError){
            errorLabel.setVisible(true);
            return;
        }
        house.addItem(name, price, quantity, value, containerName);
        errorLabel.setVisible(false);
        System.out.println("Item added: " + name);
    } 
}
