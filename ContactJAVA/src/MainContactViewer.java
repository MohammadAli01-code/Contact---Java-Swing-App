// 12

/*
    MainContactViewer is the main GUI window of the contact manager application.
    It provides:
        1.	Top panel:
            o	Search box: filters contacts in real-time using a CaretListener.
            o	Add contact button: opens AddContact dialog and refreshes the contact view.
        2.	Center panel:
            o	Displays contacts grouped in tabs (JTabbedPane) by the first letter of the first name.
            o	Each tab contains a ListContactView with a list of CompactContactView panels.
        3.	Contact retrieval:
            o	getContacts() and getContacts(String key) query the database to fetch contacts.
            o	Loads small icon images if hasImage is true.
        4.	Utility methods:
            o	resetFrame() → resets the tab view.
            o	setCurrentTab(char c) → programmatically selects a tab by its character.

*/


import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MainContactViewer extends JFrame {

    JPanel buttonsPanel, searchPanel;
    ListContactView contactPanel;
    JComponent centerPane;

    public MainContactViewer() {
        centerPane=createTabbedPane();
        this.add(centerPane);
        this.add(this.CreateTopPanel(),BorderLayout.NORTH);
        this.setTitle("Contact Manager");

        this.pack();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public JPanel CreateTopPanel(){
        JTextField searchbox=new JTextField(25);
        searchbox.addKeyListener(new KeyListener(){
            @Override
            public void keyTyped(KeyEvent e) {
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_ESCAPE)
                    resetFrame();
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
           
        });
        searchbox.addCaretListener(e->{
            this.remove(centerPane);
            ArrayList<Contact> searchResult=this.getContacts(searchbox.getText());
            centerPane=new ListContactView(searchResult);
            this.getContentPane().add(centerPane,BorderLayout.CENTER);
            this.getContentPane().repaint();
            this.getContentPane().revalidate();
        });
        URL imageUrl = getClass().getResource("/Icons/addIcon.png");
        Image iImage =new ImageIcon(imageUrl).getImage().getScaledInstance(30,30,1);
        JButton addContact=new JButton(new ImageIcon(iImage));
        addContact.setBorderPainted(false);
        addContact.setContentAreaFilled(false);
        addContact.setFocusPainted(false);
        addContact.addActionListener(e->{
            new AddContact();
            this.remove(centerPane);
            centerPane=this.createTabbedPane();
            this.getContentPane().add(centerPane,BorderLayout.CENTER);
            this.revalidate();
            this.repaint();
        });
        JPanel topPanel=new JPanel();
        topPanel.add(searchbox);
        topPanel.add(addContact);
       return topPanel;
        
    }
    
    public JTabbedPane createTabbedPane() {

        ArrayList<Contact> allcontacts = this.getContacts();
        JTabbedPane tabs = new JTabbedPane(JTabbedPane.RIGHT);

        for (int i = 0; i < allcontacts.size();) {
            String currentLabel =  allcontacts.get(i).getFname();
            if(currentLabel.length()==0) {i++; continue;}//skip contacts with empty fname
            char currentChar = allcontacts.get(i).getFname().toUpperCase().charAt(0);
            ArrayList<Contact> tablist = new ArrayList<Contact>();

            while (i < allcontacts.size()
                    && allcontacts.get(i).getFname().toUpperCase().charAt(0) == currentChar) {
                tablist.add(allcontacts.get(i));
                i++;
            }
            tabs.addTab("" + currentChar, new ListContactView(tablist));
        }
        return tabs;
    }

    public ArrayList<Contact> getContacts() {
        return getContacts(null);
    }

    public ArrayList<Contact> getContacts(String key) {
        ArrayList<Contact> contacts = new ArrayList<>();
        String query = "Select * from contacts";
        if (key != null) {
            query += " where concat(fname,' ',mname,' ',lname) like '%" + key + "%'";
        }
        query += " order by fname";
        DBManager contactdb = new DBManager();
        contactdb.setDatabase("agenda");
        Connection con = contactdb.getConnection();

        try {
            Statement st = con.createStatement();
            ResultSet res = st.executeQuery(query);
            while (res.next()) {
                int id = res.getInt("id");

                String fn = res.getString("fname"),
                        mn = res.getString("mname"),
                        ln = res.getString("lname"),
                        phone = res.getString("phone"),
                        email = res.getString("email");
                boolean hasIcon = res.getBoolean("hasImage");
                Image icon = null;
                
                if (hasIcon) {
                    BufferedImage img = ImageIO.read(new URL("http://localhost/contacts/images/profile/image" + id + ".jpg"));
                    if(img!=null)icon=img.getScaledInstance(30, 30,Image.SCALE_SMOOTH);
                }
                
                contacts.add(new Contact(id, fn, mn, ln, phone, email, icon));
                System.out.println("Loaded contact: " + fn + " " + mn + " " + ln);

            }

        } catch (SQLException ex) {
            Logger.getLogger(AddContact.class.getName()).log(Level.SEVERE, null, ex);
        } 
        catch (MalformedURLException ex) {
            Logger.getLogger(MainContactViewer.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(MainContactViewer.class.getName()).log(Level.SEVERE, null, ex);
        }

        return contacts;

    }

    public void resetFrame(){
        this.remove(centerPane);
            centerPane=this.createTabbedPane();
            this.getContentPane().add(centerPane,BorderLayout.CENTER);
            this.revalidate();
            this.repaint();
    }
    public void setCurrentTab(char c){
        JTabbedPane tabs= (JTabbedPane)centerPane;
        if(tabs!=null){
            int count=tabs.getTabCount();
            for(int i=0;i<count;i++)
            if(tabs.getTitleAt(i).equals(""+c))
            { 
                tabs.setSelectedIndex(i);
                break;
            }
            
        }
    }
}
