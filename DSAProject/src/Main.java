//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import GUI.*;
import javax.swing.*;
public class Main {

    public static void main(String[] args) {
        //Test for making an Item
        //Item newItem = new Item("Pen", 1.5, 5,1);
        Entities.Household house = new Entities.Household();
        MainFrame good = new MainFrame(house);
        //System.out.println("a");
        //System.out.println(Household.itemMap.get("Pen").amount);
        SwingUtilities.invokeLater(()->{
            good.setVisible(true);
        });
        /*AutoComplete test = new AutoComplete(new HashSet<String>(Set.of("abb", "abas", "abass", "absmas", "avmas", "beesmas", "beet"
=======
        AutoComplete test = new AutoComplete(new HashSet<String>(Set.of("abb", "abas", "absmas", "avmas", "beesmas", "beet"
        System.out.println(test.buildWords(inputs.nextLine()));*/
    //public static void MakeItem(){
            

    //}
    }
}

