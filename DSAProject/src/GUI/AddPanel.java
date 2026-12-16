package GUI;
import java.awt.*;
import javax.swing.*;
public abstract class AddPanel extends JPanel {
    protected JButton confirm = new JButton("confirm");
    protected JTextField nameField = new JTextField();
    
    public AddPanel(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(new JLabel("Add an item:"));
        add(nameField);
        add(confirm);
        confirm.addActionListener(event->add());
    }

    protected abstract void add();
}
