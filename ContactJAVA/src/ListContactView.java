// 10

/*
    ListContactView is a GUI component that displays a scrollable list of contacts using CompactContactView panels.
    It provides:
    1.	Contact listing:
        o	Shows all contacts in a scrollable JPanel.
        o	Each contact is represented as a CompactContactView.
        
    2.	Mouse interactions:
        o	Double-click → shows contact details (via JOptionPane).
        o	Right-click (button 3) → shows a context menu (JPopupMenu) with Edit/Delete options.
        o	Hover → highlights the contact panel (highlight(true/false)).

    3.	Contact management:
        o	deleteContact(Contact c) → removes the contact from the database and GUI.
        o	editContact(Contact c) → placeholder for editing functionality (currently prints to console).

*/

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.awt.event.*;
import java.sql.*;

public class ListContactView extends JPanel implements MouseListener{

    ArrayList<Contact> contacts;
    JPopupMenu popup=new JPopupMenu();

    JPanel container;

    public ListContactView(ArrayList<Contact> contacts) {
        this.contacts = contacts;
        
        container=new JPanel();
        this.createContactContainer();
        JScrollPane scroll = new JScrollPane(container);
        scroll.setPreferredSize(new Dimension(300,400));
        this.add(scroll);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getClickCount()==2){
            CompactContactView ccv =(CompactContactView )e.getSource();
            if(ccv!=null) 
                JOptionPane.showConfirmDialog(this, ccv.getContact());
        }
       
    }

    @Override
    public void mousePressed(MouseEvent e) {
        
        if(e.getButton()==3){

            CompactContactView ccv =(CompactContactView )e.getSource();
            if(ccv!=null) {
                popup=new JPopupMenu();
                JMenuItem edit=new JMenuItem("Edit");
                edit.setMnemonic('E');
                JMenuItem delete=new JMenuItem("Delete");
                delete.setMnemonic('D');
                delete.addActionListener(a->deleteContact(ccv.getContact()));
                edit.addActionListener(a->editContact(ccv.getContact()));
                popup.add(edit);
                popup.add(delete);
                popup.show(ccv, e.getX(), e.getY());
            
            }
        
        }
       
    }

    @Override
    public void mouseReleased(MouseEvent e) {
      
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        CompactContactView ccv =(CompactContactView )e.getSource();
        if(ccv!=null) ccv.highlight(true);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        CompactContactView ccv =(CompactContactView )e.getSource();
        if(ccv!=null) ccv.highlight(false);
    
    }
    
    public void deleteContact(Contact c){
        Connection con=new DBManager().getConnection();
        int id=c.getId();
        
        String query1="delete from relatives where hasrelative="+id+";";
        String query2="delete from morefields where cid="+id+";";
        String query3="delete from contacts where id="+id+";";

        try{
            Statement st=con.createStatement();
            st.execute(query1);
            st.execute(query2);
            st.execute(query3);
        }
        catch(Exception e){}
        
        for(Contact cc:contacts)
            if(cc.getId()==c.getId())
            {
                contacts.remove(cc);
                break;
            }
        
        container.removeAll();
        this.createContactContainer();
        this.repaint();
        this.revalidate();
    }
    
    public void editContact(Contact c){
        System.out.println(c+" must be edited");
    }
    
    public void createContactContainer(){
               
        container.setLayout(new GridBagLayout());
        GridBagConstraints gbc=new GridBagConstraints();
        gbc.gridy=0; 
        gbc.gridy=0; 
        gbc.weightx=1; 
        gbc.fill=GridBagConstraints.HORIZONTAL;
        for(Contact c: contacts){
            CompactContactView ccv =new CompactContactView(c);
            ccv.addMouseListener(this);
            container.add(ccv,gbc);
            gbc.gridy++;
        }
        gbc.weighty=1;
        container.add(new JLabel(),gbc);
       
    }

}
