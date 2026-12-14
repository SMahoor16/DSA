import java.util.*;
public class MainMenuPanel extends MenuPanel{
    public MainMenuPanel(MainFrame navigator){
        super(new ArrayList<MenuOption>(List.of(
            new MenuOption("add", () -> {
                navigator.setAction("add");
                navigator.showScreen("type");
                System.out.println("yeah");
            }),
            new MenuOption("find", () -> {
                navigator.setAction("find");
                navigator.showScreen("type");
            })
        )));
    }

}
