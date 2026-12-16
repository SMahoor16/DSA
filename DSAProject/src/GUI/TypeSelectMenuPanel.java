package GUI;
import java.util.*;

public class TypeSelectMenuPanel extends MenuPanel {
    public TypeSelectMenuPanel(MainFrame navigator){
        super(new ArrayList<MenuOption>(List.of(
            new MenuOption("item", () -> {
                navigator.setType("item");
                navigator.showScreen(navigator.getAction() + navigator.getType_());
            }),
            new MenuOption("container", () -> {
                navigator.setType("container");
                navigator.showScreen(navigator.getAction() + navigator.getType_());
            }),
            new MenuOption("room", () -> {
                navigator.setType("room");
                navigator.showScreen(navigator.getAction() + navigator.getType_());
            })
        )));
    }
}
