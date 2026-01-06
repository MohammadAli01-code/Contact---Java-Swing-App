// 6

/*
    ExtraField is a dynamic GUI component used to add custom additional fields to a contact.
    It is used in AddContact to let the user enter extra information beyond the standard fields (like hobbies, secondary phone, address, etc.).
    Key features:
        1.	Text input:
            o	JTextField valueField stores the value typed by the user.
            o	Caret listener updates the internal value whenever the user types.
        2.	Remover button:
            o	JButton remover allows removing this field from the form.
            o	Calls RemoverListener.removeField(id) to notify AddContact to remove it.
        3.	Titled border:
            o	Shows the field label on the panel (BorderFactory.createTitledBorder(label)).

*/

import javax.swing.*;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.text.Caret;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExtraField extends JPanel implements  CaretListener, ActionListener {

    int id;
    private String label;
    JTextField valueField = new JTextField(25);
    String value;
    
    JButton remove = new JButton("X");

    private RemoverListener removerListener;

    public ExtraField(int id, String label, RemoverListener removerListener) {
        this.id = id;
        this.label = label;
        this.removerListener = removerListener;

        remove.addActionListener(this);
        valueField.addCaretListener(this);

        this.setBorder(BorderFactory.createTitledBorder(label));
        this.add(valueField);
        this.add(remove);
    }

    public ExtraField(int id,String label, RemoverListener removerListener,int columnsWidth){
        this(id,label,removerListener);
        valueField.setColumns(columnsWidth);
        
    }
    
    public String caretUpdate(){
        value = valueField.getText();
        return value;
    }

    public String getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       this.removerListener.removeField(this.id);
    }

    @Override
    public void caretUpdate(CaretEvent e) {
        this.value=valueField.getText();
    }

   
}
