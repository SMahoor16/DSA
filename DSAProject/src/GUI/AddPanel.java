package GUI;

import java.awt.*;
import javax.swing.*;


public abstract class AddPanel extends JPanel {
    protected final JButton confirm = new JButton("Add");
    protected final JTextField nameField = new JTextField(18);
    protected final JLabel errorLabel = new JLabel("Invalid input. Check fields and try again.");
    private int nextRow;

    protected AddPanel(String title) {
        setLayout(new GridBagLayout());

        JLabel heading = new JLabel(title);
        heading.setFont(heading.getFont().deriveFont(18f));
        GridBagConstraints headingConstraints = constraints(0, nextRow++);
        headingConstraints.gridwidth = 2;
        headingConstraints.anchor = GridBagConstraints.LINE_START;
        add(heading, headingConstraints);

        addField("Name:", nameField);
        errorLabel.setVisible(false);
        confirm.addActionListener(event -> add());
    }

    protected final void addField(String labelText, Component field) {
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
    }

    protected final void end() {
        GridBagConstraints errorConstraints = constraints(0, nextRow++);
        errorConstraints.gridwidth = 2;
        errorConstraints.anchor = GridBagConstraints.LINE_START;
        add(errorLabel, errorConstraints);

        GridBagConstraints buttonConstraints = constraints(1, nextRow++);
        buttonConstraints.anchor = GridBagConstraints.LINE_END;
        add(confirm, buttonConstraints);
    }


    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = column;
        c.gridy = row;
        c.insets = new Insets(6, 8, 6, 8);
        return c;
    }

    protected abstract void add();
}
