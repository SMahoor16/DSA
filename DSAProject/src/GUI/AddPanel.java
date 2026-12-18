package GUI;

import Entities.Household;
import java.awt.*;
import javax.swing.*;

/**Abstract class for adding screen */
public abstract class AddPanel extends JPanel {
    protected final JButton confirm = new JButton("Add");
    protected final JButton back = new JButton("Back");
    protected final JTextField nameField = new JTextField(18);
    protected final CardLayout nameErrors = new CardLayout();
    JPanel nameMessages = new JPanel(nameErrors);
    JLabel emptyField = new JLabel("Please input a value.");
    protected final JLabel errorLabel = new JLabel("Invalid input. Check fields and try again.");
    private int nextRow;
    protected Household house;
    protected JLabel heading;
    /**constructs an AddPanel taking a title and a MainFrame navigator */
    protected AddPanel(String title, MainFrame navigator) {
        this.house = navigator.getHousehold();
        setLayout(new GridBagLayout());
        heading = new JLabel(title);
        heading.setFont(heading.getFont().deriveFont(18f));
        GridBagConstraints headingConstraints = constraints(0, nextRow++);
        headingConstraints.gridwidth = 2;
        headingConstraints.anchor = GridBagConstraints.LINE_START;
        add(heading, headingConstraints);
        nameMessages.add(emptyField, "empty");
        nameMessages.add(new JLabel("Already exists."), "dupe");
        nameMessages.setVisible(false);
        addField("Name:", nameField, nameMessages);
        errorLabel.setVisible(false);
        confirm.addActionListener(event -> add());
        back.addActionListener(event -> navigator.showScreen("main"));
    }

    /** called by subclasses to make a new textField (or dropdown or otherwise) */
    protected final void addField(String labelText, Component field, Component errorMessage) {
        int row = nextRow++;
        JLabel label = new JLabel(labelText);
        GridBagConstraints labelConstraints = constraints(0, row);
        labelConstraints.anchor = GridBagConstraints.LINE_START;
        add(label, labelConstraints);

        GridBagConstraints fieldConstraints = constraints(1, row);
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        add(field, fieldConstraints);
        label.setLabelFor(field);

        GridBagConstraints errorMessageConstraints = constraints(2, row);
        errorMessageConstraints.anchor = GridBagConstraints.LINE_END;
        add(errorMessage, errorMessageConstraints);
    }


    /** creates back and confirm buttons, as well as error message */
    protected final void end() {
        GridBagConstraints errorConstraints = constraints(0, nextRow++);
        errorConstraints.gridwidth = 2;
        errorConstraints.anchor = GridBagConstraints.LINE_START;
        add(errorLabel, errorConstraints);

        GridBagConstraints confirmConstraints = constraints(1, nextRow);
        confirmConstraints.anchor = GridBagConstraints.CENTER;
        add(confirm, confirmConstraints);

        GridBagConstraints backConstraints = constraints(2, nextRow);
        backConstraints.anchor = GridBagConstraints.LINE_END;
        add(back, backConstraints);
    }

    /**helper */
    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = column;
        c.gridy = row;
        c.insets = new Insets(5, 10, 5, 10);
        return c;
    }

    /** abstract method thats called by confirm button */
    protected abstract void add();

    /**helper for fields */
    public static Integer parsePositiveInt(String value){
        try{
            int val = Integer.parseInt(value);
            if(val > 0) return val;
            return null;
        }
        catch(NumberFormatException e){
            return null;
        }
    }
    /**helper for fields */
    public static Double parseNonnegativeDouble(String value){
        try{
            double val = Double.parseDouble(value);
            if(val >= 0) return val;
            return null;
        }
        catch(NumberFormatException e){
            return null;
        }
    }
}
