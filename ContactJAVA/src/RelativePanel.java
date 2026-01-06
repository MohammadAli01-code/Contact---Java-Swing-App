// 7

/*
    RelativePanel is a GUI component representing a single relative of a contact.
    It is used in AddContact to:
        1.	Display the name of the relative (Contact.toString()).
        2.	Show a remove button to delete this relative from the contact's relatives list.
        3.	Display a titled border with the type of relation (e.g., "Brother", "Mother").

*/

import javax.swing.*;
import java.awt.*;

public class RelativePanel extends JPanel {

    JButton removeButton = new JButton("X");

    public RelativePanel(Contact c, String relation){

        JLabel contactLabel=new JLabel(c.toString(),SwingConstants.LEFT);

        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc=new GridBagConstraints();

        gbc.fill=GridBagConstraints.HORIZONTAL;
        gbc.weightx=1;gbc.gridx=1;
        this.add(contactLabel,gbc);
        
        removeButton.setBorderPainted(false);
        removeButton.setContentAreaFilled(false);
        removeButton.setFocusPainted(false);

        gbc.gridx=2; gbc.weightx=0.15;
        this.add(removeButton,gbc);
        
        this.setBorder(BorderFactory.createTitledBorder(relation));
    }

    public JButton getRemoveButton() {
        return removeButton;
    }

}
