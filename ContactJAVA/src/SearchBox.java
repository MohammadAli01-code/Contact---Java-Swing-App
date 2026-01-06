// 9

/*
    SearchBox is a custom editable combo box for searching and selecting contacts.
    It is used in AddContact to:
        1.	Allow users to type and search contacts by name in real time.
        2.	Dynamically filter the list as the user types.
        3.	Notify the RelativesHandler (i.e., AddContact) when a contact is selected to add it as a relative.

*/

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;

public class SearchBox extends JComboBox<Contact> implements ItemListener, CaretListener {

    private ArrayList<Contact> allContacts;   // original full list
    private JTextField editorField;
    String search_key = "", relationship = "";
    RelativesHandler handler;
    Contact selectedContact;

    public SearchBox(ArrayList<Contact> contacts, RelativesHandler h) {
        super();
        this.handler = h;
        this.allContacts = new ArrayList<>(contacts);  // keep full list
        setEditable(true);

        editorField = (JTextField) getEditor().getEditorComponent();
        //editorField.getDocument().addDocumentListener(this);
        editorField.addCaretListener(this);
        this.addItemListener(this);
        updateModel(allContacts);

    }

    private void updateModel(List<Contact> list) {
        editorField.removeCaretListener(this);
        this.removeItemListener(this);

        DefaultComboBoxModel<Contact> model = new DefaultComboBoxModel<>();
        Contact empty = new Contact(-1, search_key, "", "", "", "", null);
        model.addElement(empty);
        for (Contact c : list) {
            model.addElement(c);
        }
        setModel(model);

        editorField.addCaretListener(this);
        this.addItemListener(this);
    }

    public void asyncFilter() {
        SwingUtilities.invokeLater(this::filter);
    }

    public void filter() {

        search_key = editorField.getText();

        ArrayList<Contact> filtredList = new ArrayList<Contact>();
        for (Contact c : allContacts) {
            String fullname = c.getFname() + " " + c.getMname() + " " + c.getLname();
            if (fullname.toLowerCase().contains(search_key.trim().toLowerCase())) {
                filtredList.add(c);
            }
        }
        if (filtredList.isEmpty()) {
            this.setPopupVisible(false);
        } else {
            this.updateModel(filtredList);
            this.setPopupVisible(true);
        }

    }

    public void newItemSelected() {
        String ans = JOptionPane.showInputDialog("Enter the relationship with relative", "relative");
        if (ans != null) {
            relationship = ans;
            handler.addRelative(selectedContact, ans);
            search_key = "";
            updateModel(this.allContacts);
        }

    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            selectedContact=(Contact)e.getItem();
            this.newItemSelected();
        }
    }

    @Override
    public void caretUpdate(CaretEvent e) {
        this.asyncFilter();
    }
}
