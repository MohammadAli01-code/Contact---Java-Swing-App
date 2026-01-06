// 8

/*
    CompactContactView is a GUI component (extends JPanel) that displays a small, summarized view of a contact.
    It is used for listing contacts in a compact format, showing:
        1.	Full name (fname + mname + lname)
        2.	Phone number
        3.	Profile icon (if available)

    It also has a highlight feature to visually indicate selection.

*/

import javax.swing.*;
import javax.swing.border.LineBorder;

import java.awt.*;

public class CompactContactView extends JPanel{

    private JLabel icon, fullName, phone;
    private Contact contact;

    public CompactContactView(Contact c){
        this.contact=c;

        String full_name=contact.getFname()+" "+contact.getMname()+" "+contact.getLname();

        fullName=new JLabel(full_name);

        phone = new JLabel(contact.getPhone());

        icon=new JLabel();
        if(c.icon!=null)
        icon.setIcon(new ImageIcon(c.icon));
        
        this.setBorder(new LineBorder(Color.gray,1,true));
         
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.fill=GridBagConstraints.HORIZONTAL;
        gbc.weightx=1;
        this.add(fullName,gbc);
        gbc.gridy=1;
        this.add(phone,gbc);
        gbc.gridy=0; gbc.gridx=1; gbc.gridheight=2;gbc.weightx=0.15;
        this.add(icon,gbc);
    }
    
    public Contact getContact(){
        return this.contact;
    }

    public void highlight(boolean active){
        this.setOpaque(active);
        this.setBackground((active?Color.cyan:Color.lightGray));

    }

}
