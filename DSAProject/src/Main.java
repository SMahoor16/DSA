//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;

import Entities.Item;
import GUI.MainFrame;
public class Main {

    public static void main(String[] args) {
        //Test for making an Item
        Item newItem = new Item("Pen", 1.5, 5,1);
        MainFrame good = new MainFrame();
        System.out.println("a");
        //System.out.println(Household.itemMap.get("Pen").amount);
        SwingUtilities.invokeLater(()->{
            good.setVisible(true);
        });
    }
    public static void MakeItem(){
            

    }
}

