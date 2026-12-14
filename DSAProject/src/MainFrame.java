import java.awt.*;
import javax.swing.*;
public class MainFrame extends JFrame {
    private CardLayout cards = new CardLayout();
    private JPanel screens = new JPanel(cards);
    private String action = "";
    private String type = "";
    public MainFrame(){
        super("Main");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,200);
        setLocationRelativeTo(null);
        add(screens);
        screens.add(new MainMenuPanel(this), "mainmenu");
        screens.add(new AddItemPanel(), "additem");
        screens.add(new TypeSelectMenuPanel(this), "type");
        cards.show(screens, "mainmenu");
    }

    public String getAction() { return action; }
    public String getType_() { return type; }
    public void setAction(String action){ 
        this.action = action; 
    }
    public void setType(String type) { 
        this.type = type; 
    }

    public void showScreen(String screen){
        cards.show(screens, screen);
    }
}
