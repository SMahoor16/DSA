package GUI;

import Entities.*;
import java.awt.*;
import javax.swing.*;

/** Looks up an object by name in the selected Household map. */
public class SearchPanel extends JPanel {
    private Household house;
    private MainFrame navigator;
    private String type;
    private AutoCompleteField searchBox;
    private JButton confirm = new JButton("confirm");
    private JButton back = new JButton("back");
    private boolean refreshingSuggestions;

    /** Instantiates a search panel given a mainframe and entity type (item, container, room) */
    public SearchPanel(MainFrame navigator, String type){
        this.navigator = navigator;
        this.house = navigator.getHousehold();
        this.type = type;
        AutoComplete boxCompleter;
        switch(type){
            case "item" -> boxCompleter = house.itemTrie;
            case "container" -> boxCompleter = house.containerTrie;
            case "room" -> boxCompleter = house.roomTrie;
            default -> boxCompleter = house.itemTrie;
        }
        searchBox = new AutoCompleteField(boxCompleter);
        setLayout(new GridBagLayout());
        JLabel heading = new JLabel("Search for " + type + "s");
        heading.setFont(heading.getFont().deriveFont(18f));
        GridBagConstraints headingConstraints = constraints(0, 0);
        headingConstraints.anchor = GridBagConstraints.LINE_START;
        add(heading, headingConstraints);
        GridBagConstraints searchBoxConstraints = constraints(0,1);
        searchBoxConstraints.anchor = GridBagConstraints.LINE_START;
        searchBoxConstraints.weightx = 1;
        searchBoxConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(searchBox, searchBoxConstraints);
        confirm.addActionListener(event -> confirm());
        GridBagConstraints confirmConstraints = constraints(0,2);
        confirmConstraints.anchor = GridBagConstraints.CENTER;
        add(confirm, confirmConstraints);
        back.addActionListener(event -> navigator.showScreen("main"));
        GridBagConstraints backConstraints = constraints(1, 2);
        confirmConstraints.anchor = GridBagConstraints.LINE_END;
        add(back, backConstraints);

    }

    /** Returns output of location of object on confirming lookup */
    private void confirm() {
        String input = (String)searchBox.getEditor().getItem();
        System.out.println("found it");
        switch(type){
            case "item":
                System.out.println("in container " + Household.itemMap.get(input).item.getContainer().getName());
            case "container":
                System.out.println("in room " + navigator.getHousehold().containerMap.get(input).getRoom().getName());
        }
    }

    /**helper for UI */
    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = column;
        c.gridy = row;
        c.insets = new Insets(5, 10, 5, 10);
        return c;
    }
}
