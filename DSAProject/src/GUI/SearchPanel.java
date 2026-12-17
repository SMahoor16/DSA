package GUI;

import Entities.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** Looks up an object by name in the selected Household map. */
public class SearchPanel extends JPanel {
    private final Household house;
    private final MainFrame navigator;
    private final String type;
    private final JComboBox<String> searchBox = new JComboBox<>();
    private final JLabel result = new JLabel(" ");

    public SearchPanel(MainFrame navigator, Household house, String type) {
        this.navigator = navigator;
        this.house = house;
        this.type = type;
        setLayout(new GridBagLayout());

        JLabel title = new JLabel("Find a " + type + ":");
        title.setFont(title.getFont().deriveFont(18f));
        searchBox.setEditable(true);
        searchBox.setMaximumRowCount(8);
        JButton find = new JButton("Find");
        JButton back = new JButton("Back");

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.anchor = GridBagConstraints.LINE_START;
        add(title, c);
        c.gridy++;
        add(new JLabel("Name:"), c);
        c.gridy++;
        c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1;
        add(searchBox, c);
        c.gridy++; c.fill = GridBagConstraints.NONE;
        add(result, c);
        c.gridy++; c.gridwidth = 1; c.gridx = 0;
        add(find, c);
        c.gridx = 1;
        add(back, c);

        JTextField editor = (JTextField) searchBox.getEditor().getEditorComponent();
        editor.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { refreshSuggestions(); }
            public void removeUpdate(DocumentEvent e) { refreshSuggestions(); }
            public void changedUpdate(DocumentEvent e) { refreshSuggestions(); }
        });
        find.addActionListener(e -> findObject());
        searchBox.addActionListener(e -> findObject());
        back.addActionListener(e -> navigator.showScreen("main"));
        refreshSuggestions();
    }

    private Set<String> names() {
        if ("room".equals(type)) return house.roomMap.keySet();
        if ("container".equals(type)) return house.containerMap.keySet();
        if ("item".equals(type)) return Household.itemMap.keySet();
        return Collections.emptySet();
    }

    private void refreshSuggestions() {
        JTextField editor = (JTextField) searchBox.getEditor().getEditorComponent();
        String query = editor.getText();
        String selected = query;
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        if (query.isEmpty()) {
            for (String name : names()) model.addElement(name);
        } else {
            for (String name : names()) {
                if (name.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) model.addElement(name);
            }
        }
        searchBox.setModel(model);
        searchBox.setSelectedItem(selected);
        if (!query.isEmpty() && model.getSize() > 0 && searchBox.isShowing()) searchBox.showPopup();
    }

    private void findObject() {
        Object value = searchBox.getEditor().getItem();
        String name = value == null ? "" : value.toString().trim();
        if (name.isEmpty()) {
            result.setText("Enter a name to search.");
            return;
        }
        if ("room".equals(type)) {
            Room room = house.roomMap.get(name);
            result.setText(room == null ? "No room named '" + name + "'." : "Room: " + room.getName() + " (capacity " + room.getCapacity() + ")");
        } else if ("container".equals(type)) {
            Entities.Container container = house.containerMap.get(name);
            result.setText(container == null ? "No container named '" + name + "'." : "Container: " + container.getName());
        } else {
            Pair pair = Household.itemMap.get(name);
            result.setText(pair == null ? "No item named '" + name + "'." : "Item: " + pair.item.getName() + " (quantity " + pair.amount + ")");
        }
    }
}