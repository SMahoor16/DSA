package GUI;

import Entities.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** Looks up an object by name in the selected Household map. */
public class SearchPanel extends AddPanel {
    private final Household house;
    private final MainFrame navigator;
    private final String type;
    private final JTextField searchBox = new JTextField();
    private final JPanel searches = new JPanel();
    private final JLabel result = new JLabel(" ");
    private boolean refreshingSuggestions;

    public SearchPanel(MainFrame navigator, Household house, String type){
        super("find item", navigator, house);
        this.navigator = navigator;
        this.house = house;
        this.type = type;

        end();
        
    }

    private Set<String> names() {
        if ("room".equals(type)) return house.roomMap.keySet();
        if ("container".equals(type)) return house.containerMap.keySet();
        if ("item".equals(type)) return Household.itemMap.keySet();
        return Collections.emptySet();
    }

    protected void add(){

    }

    private void findObject() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            result.setText("Enter a name to search.");
            return;
        }
        Item find = Household.itemMap.get(name).item;
        if (find == null){
            for(String s : house.itemTrie.buildWords(name) ){
                searches.add(new JLabel(s));
            }
        }
    }
}
