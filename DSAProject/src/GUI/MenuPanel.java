package GUI;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
/** template for menus (main menu, menu for selecting type). */
public class MenuPanel extends JPanel {
    /** constructor, allows you to customize the menu with as  many buttons as you want */
    public MenuPanel(String title, ArrayList<MenuOption> options){
        setLayout(new GridBagLayout());
        JLabel heading = new JLabel(title);
        heading.setFont(heading.getFont().deriveFont(18f));
        GridBagConstraints headingConstraints = constraints(0, 0);
        headingConstraints.gridwidth = 2;
        headingConstraints.anchor = GridBagConstraints.LINE_START;
        add(heading, headingConstraints);
        for(int i = 0; i < options.size(); i++){
            MenuOption option = options.get(i);
            JButton button = new JButton(option.name());
            GridBagConstraints confirmConstraints = constraints(1, i+1);
            confirmConstraints.anchor = GridBagConstraints.CENTER;
            add(button, confirmConstraints);
            button.addActionListener(event -> option.action().run());
        }
    }

    /** helper wit UI */
    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = column;
        c.gridy = row;
        c.insets = new Insets(5, 10, 5, 10);
        return c;
    }
}

/** data structure to store button purpose */
record MenuOption(String name, Runnable action){}
