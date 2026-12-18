package GUI;
import Entities.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
/** UI frame that everything is held in, as well as controller for UI and displays */
public class MainFrame extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel screens = new JPanel(cards);
    private Household house;
    private String action = "";
    private String type = "";
    /** constructs mainframe given house */
    public MainFrame(Household house){
        super("Main");
        this.house = house;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(960,540);
        setLocationRelativeTo(null);
        add(screens);
        MenuPanel mainMenu = new MenuPanel("HomeIndexer", new ArrayList<>(java.util.List.of(
            new MenuOption("add", () -> {
                this.setAction("add");
                this.showScreen("type");
                System.out.println("test");
            }),
            new MenuOption("find", () -> {
                this.setAction("find");
                this.showScreen("type");
            })
        )));
        MenuPanel typeSelectMenu = new MenuPanel("What type of object are you selecting?", new ArrayList<MenuOption>(List.of(
            new MenuOption("item", () -> {
                this.setType("item");
                this.showScreen(this.getAction() + this.getType_());
            }),
            new MenuOption("container", () -> {
                this.setType("container");
                this.showScreen(this.getAction() + this.getType_());
            }),
            new MenuOption("room", () -> {
                this.setType("room");
                this.showScreen(this.getAction() + this.getType_());
            })
        )));
        screens.add(mainMenu, "main");
        screens.add(new AddItemPanel(this), "additem");
        screens.add(new AddContainerPanel(this, ""), "addcontainer");
        screens.add(new AddRoomPanel(this), "addroom");
        screens.add(new SearchPanel(this, "item"), "finditem");
        screens.add(new SearchPanel(this, "container"), "findcontainer");
        screens.add(new SearchPanel(this, "room"), "findroom");
        screens.add(typeSelectMenu, "type");
        cards.show(screens, "main");
    }

    /** Returns the household shown in this frame. */
    public Household getHousehold(){ return house; }
    /** Returns the current action. */
    public String getAction() { return action; }
    /** Returns the current type. */
    public String getType_() { return type; }
    /** Sets the current action. */
    public void setAction(String action){ 
        this.action = action; 
    }
    /** Sets the current type. */
    public void setType(String type) { 
        this.type = type; 
    }

    /** changes panel shown. */
    public void showScreen(String screen){
        cards.show(screens, screen);
    }
}
