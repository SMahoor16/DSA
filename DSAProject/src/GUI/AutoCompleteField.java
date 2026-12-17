package GUI;

import javax.swing.*;
import javax.swing.event.*;
public class AutoCompleteField extends JComboBox<String>{
    JTextField field;
    AutoComplete trie;
    public AutoCompleteField(AutoComplete trie){
        setEditable(true);
        this.trie = trie;
        field = (JTextField) getEditor().getEditorComponent();
        field.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {updateDropdown();}
            public void removeUpdate(DocumentEvent e) {updateDropdown();}
            public void changedUpdate(DocumentEvent e) {updateDropdown();}
        });
    }

    private void updateDropdown(){
        String prefix = field.getText();
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for(String s : trie.buildWords(prefix)){
            model.addElement(s);
        }
        setModel(model);
        setSelectedItem(prefix);
        if(!prefix.isEmpty() && model.getSize() > 0) showPopup();
    }
}
