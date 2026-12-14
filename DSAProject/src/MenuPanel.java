import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
public abstract class MenuPanel extends JPanel {
    protected MenuPanel(ArrayList<MenuOption> options){
        setLayout(new GridLayout(options.size(), 0));
        for(MenuOption option : options){
            JButton button = new JButton(option.name());
            button.addActionListener(event -> option.action());
            add(button);
        }
    }
}


record MenuOption(String name, Runnable action){}
