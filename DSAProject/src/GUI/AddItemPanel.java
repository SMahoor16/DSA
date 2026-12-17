package GUI;

import Entities.Household;
import Entities.Item;
import Entities.Pair;
import javax.swing.JComboBox;
import javax.swing.JTextField;

/** Form for creating an item with all of its values. */
public class AddItemPanel extends AddPanel {
    private final JTextField priceField = new JTextField(18);
    private final JTextField quantityField = new JTextField(18);
    private final JComboBox<String> valueField = new JComboBox<>(new String[] {
        "Low Value", "Low-Mid Value", "Mid-High Value", "High Value"
    });

    public AddItemPanel() {
        super("Add an item");
        addField("Price:", priceField);
        addField("Quantity:", quantityField);
        addField("Value:", valueField);
        end();
    }

    @Override
    protected void add() {
        try {
            String name = nameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int quantity = Integer.parseInt(quantityField.getText().trim());
            int value = valueField.getSelectedIndex() + 1;

            if (name.isEmpty() || price < 0 || quantity <= 0) {
                errorLabel.setVisible(true);
                return;
            }

            Item item = new Item(name, price, quantity);
            item.setValue(value);
            Household.itemMap.put(name, new Pair(item, quantity));
            errorLabel.setVisible(false);
            System.out.println("Item added: " + item.getName());
        } 
        catch (NumberFormatException e) {
            errorLabel.setVisible(true);
        }
    }
}
