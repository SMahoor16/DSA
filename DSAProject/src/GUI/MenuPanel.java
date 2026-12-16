package GUI;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
public class MenuPanel extends JPanel {
    public MenuPanel(ArrayList<MenuOption> options){
        setLayout(new GridLayout(options.size(), 0));
        for(MenuOption option : options){
            JButton button = new JButton(option.name());
            add(button);
            button.addActionListener(event -> option.action().run());
        }
    }
}


record MenuOption(String name, Runnable action){}
