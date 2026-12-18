package GUI;

import javax.swing.*;
import javax.swing.event.*;
/** custom textfield/dropdown that shows autocomplete options */
public class AutoCompleteField extends JComboBox<String>{
    JTextField field;
    AutoComplete trie;
    private boolean updatingDropdown;
    /** Creates an autocomplete field using the given trie. */
    public AutoCompleteField(AutoComplete trie){
        setEditable(true);
        this.trie = trie;
        field = (JTextField) getEditor().getEditorComponent();
        field.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {if(!updatingDropdown)updateDropdown();}
            public void removeUpdate(DocumentEvent e) {if(!updatingDropdown)updateDropdown();}
            public void changedUpdate(DocumentEvent e) {if(!updatingDropdown)updateDropdown();}
        });
    }

    /** keeps the dropdown updating as you enter keys */
    private void updateDropdown(){
        SwingUtilities.invokeLater(()->{
            String prefix = field.getText();
            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
            for(String s : trie.buildWords(prefix)){
                model.addElement(s);
            }
            updatingDropdown = true;
            try {
                setModel(model);
                setSelectedItem(prefix);
            }finally{
                updatingDropdown = false;
            }
            if(!prefix.isEmpty() && model.getSize() > 0) showPopup();
            else hidePopup();
        });
    }
}
