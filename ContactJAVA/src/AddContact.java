// 11

/*
    AddContact is a dialog window for adding a new contact to the application.
    It handles:
    1.	Input fields for contact details:
        o	First, middle, last names
        o	Phone and email
    2.	Profile image management:
        o	Uploading and removing images
        o	Scaling the images for display
    3.	Relatives selection:
        o	Choosing related contacts via SearchBox
        o	Storing them in a list of Relative objects
    4.	Extra fields:
        o	Dynamically adding additional information using ExtraField
    5.	Saving the contact:
        o	Inserts data into the database (contacts, morefields, relatives)
        o	Uploads images via ImageUploader
    6.	Canceling:
        o	Disposes the dialog without saving

    It also implements listeners:
        •	ActionListener → Handles button clicks (save, cancel, upload/remove image, add more fields)
        •	RemoverListener → Removes extra fields
        •	RelativesHandler → Handles adding relatives

*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.filechooser.FileNameExtensionFilter;


public class AddContact extends JDialog implements ActionListener, RemoverListener, RelativesHandler{

    JButton uploadImage= new JButton("Set image.."), 
            removeImage= new JButton("Remove image");
    
    Image iconImage,profileImage;

    JLabel imageContainer=new JLabel();

    JTextField fname=new JTextField(30),
               mname=new JTextField(30),
               lname=new JTextField(30),
               phone=new JTextField(30),
               email=new JTextField(30);

    SearchBox relatives;
    
    JButton save=new JButton("Save"),
            cancel=new JButton("Cancel");

    ArrayList<Relative> relativesList = new ArrayList<Relative>();
    
    ArrayList<ExtraField> extraFields=new ArrayList<ExtraField>();

    JPanel relativesPanel;

    private int currentExtraId=0;

    JButton addMore=new JButton("Add more fields..");
            
    
    public AddContact(){
        
        this.getContentPane().setLayout(new BoxLayout(this.getContentPane(),BoxLayout.Y_AXIS));
        this.setModal(true);
        
        fname.setMinimumSize(new Dimension(200,30));
        mname.setMinimumSize(new Dimension(200,30));
        lname.setMinimumSize(new Dimension(200,30));
        
        addMore.addActionListener(this);
        save.addActionListener(this);
        cancel.addActionListener(this);
        uploadImage.addActionListener(this);
        removeImage.addActionListener(this);
        
        this.setMinimumSize(new Dimension(200,200));
        
        
        JPanel p0 =new JPanel();

        p0.setLayout(new BoxLayout(p0,BoxLayout.Y_AXIS));
        p0.setBorder(BorderFactory.createTitledBorder("Profile image"));

        imageContainer.setPreferredSize(new Dimension(150,150));
        imageContainer.setAlignmentX(Component.CENTER_ALIGNMENT);

        p0.add(imageContainer);

        JPanel p01=new JPanel();
        p01.add(uploadImage);
        p01.add(removeImage);
        p01.setPreferredSize(new Dimension(150,30));

        p0.add(p01);
        this.add(p0);
        
        
        JPanel p1 =new JPanel();
        p1.setBorder(BorderFactory.createTitledBorder("First Name"));
        p1.add(fname);
        this.add(p1);
                
        JPanel p2 =new JPanel();
        p2.setBorder(BorderFactory.createTitledBorder("Middle Name"));
        p2.add(mname);
        this.add(p2);
                
        JPanel p3 =new JPanel();
        p3.setBorder(BorderFactory.createTitledBorder("Last Name"));
        p3.add(lname);
        this.add(p3);
              
        JPanel p4 =new JPanel();
        p4.setBorder(BorderFactory.createTitledBorder("Phone"));
        p4.add(phone);
        this.add(p4);
                
       ArrayList<Contact> clist=this.getContacts();
        for (Contact c:clist) {
            System.out.println(c);
        }
        
        relatives =new SearchBox(clist,this);
        relativesPanel =new JPanel();
        relativesPanel.setLayout(new BoxLayout(relativesPanel,BoxLayout.Y_AXIS));
        relativesPanel.setBorder(BorderFactory.createTitledBorder("Relative"));
        relativesPanel.add(relatives);     
        this.add(relativesPanel);
               
        
        JPanel p5 =new JPanel();
        p5.setBorder(BorderFactory.createTitledBorder("Email"));
        p5.add(email);
        this.add(p5);
        
        for(ExtraField EF: extraFields){
            this.add(EF);
            
        }
        this.add(addMore);
                
        JPanel p6 =new JPanel();
        p6.add(save);
        p6.add(cancel);
        this.add(p6);
        this.pack();
                
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setVisible(true);
    }
    
    public void removeField(int id){
        Container container=this.getContentPane();
        int count=container.getComponentCount();
        for (int index = 0; index < count; index++) {
            Component c= container.getComponent(index);
            
            if(c instanceof ExtraField){
                
                ExtraField EF = (ExtraField)c;
                if(EF.id==id){
                    container.remove(index);
                    extraFields.remove(EF);
                    this.pack();
                    this.invalidate();
                    container.repaint();
                    break;
                }
            }
            
            
        }
        
        System.out.println("ExtraFields count="+extraFields.size());
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton s=(JButton)e.getSource(); 
        if(s!=null){
            if(s==removeImage){
                imageContainer.setIcon(null);
                profileImage=null;
                iconImage=null;
            }
            if(s==uploadImage){
                selectProfileImage();
            }
            if(s==addMore){
                String label=JOptionPane.showInputDialog("Enter Field Label:","Phone");
                if(label==null) return;
                
                System.out.println("Current id="+this.currentExtraId);
                ExtraField EF =new ExtraField(currentExtraId++,label,this,25);
                this.extraFields.add(EF);
                int index=this.getContentPane().getComponentCount();
                
                this.add(EF, index-2);
                this.pack();
                this.invalidate();
                this.getContentPane().repaint();
                
            }
            if(s==save){
                String query="INSERT INTO contacts(fname,mname,lname,phone,email,hasImage) VALUES(?,?,?,?,?,?)";
                DBManager contactdb=new DBManager();
                contactdb.setDatabase("agenda");
                Connection con=contactdb.getConnection();
                
                try {
                    PreparedStatement st=con.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
                    st.setNString(1,fname.getText());
                    st.setNString(2,mname.getText());
                    st.setNString(3,lname.getText());
                    st.setNString(4,phone.getText());
                    st.setNString(5,email.getText());
                    st.setBoolean(6, profileImage!=null);
                    st.executeUpdate();
                    
                    ResultSet ids=st.getGeneratedKeys();
                    ids.next();
                    int id=ids.getInt(1);
                    System.out.println("the auto generated id is "+id);
                
                    if(profileImage!=null){
                        try{
                            ImageUploader.uploadImage(id,profileImage,"http://localhost/contacts/images/profile_uploader.php");
                            ImageUploader.uploadImage(id,iconImage,"http://localhost/contacts/images/icon_uploader.php");
                       
                        }
                        catch(Exception E){}
                    }
                    if(!extraFields.isEmpty()){
                        String mf_query="insert into morefields values";
                        boolean isFirst=true;
                        for (ExtraField EF:extraFields) {
                            if(!isFirst) mf_query+=", "; 
                            mf_query += "("+id+",'"+EF.getLabel()+"','"+EF.getValue()+"')";
                        isFirst=false;
                        }
                        mf_query+=" ;";
                    
                        Statement s2=con.createStatement();
                        s2.execute(mf_query);                      
                    
                    }
                    for(Relative r:relativesList){
                        String relative_query=
                        "insert into relatives values("+id+","+r.getContact().getId()+",'"+r.getRelation()+"');";
                                                                        
                        Statement s2=con.createStatement();
                        s2.execute(relative_query);
                        
                    }
                    
                    
                } catch (SQLException ex) {
                    Logger.getLogger(AddContact.class.getName()).log(Level.SEVERE, null, ex);
                }
                this.dispose();
            }
            if(s==cancel){
                this.dispose();
            }
        }
    
    }
    
    public ArrayList<Contact> getContacts(){
        return getContacts(null);
    }
    public ArrayList<Contact> getContacts(String key){
        ArrayList<Contact> contacts=new ArrayList<>();
       String query="Select * from contacts";
       if(key!=null){
       query+= " where fname like '%"+key+"%'";
       }
                DBManager contactdb=new DBManager();
                contactdb.setDatabase("agenda");
                Connection con=contactdb.getConnection();
                
                try {
                    Statement st=con.createStatement();
                    ResultSet res= st.executeQuery(query);
                    while(res.next()){
                        int id =res.getInt("id");
                        
                     String fn=res.getString("fname"),
                            mn=res.getString("mname"),
                            ln=res.getString("lname"),
                             phone=res.getString("phone"),
                             email=res.getString("email");
                             
                             contacts.add(new Contact(id,fn,mn,ln,phone,email,null));
                    
                    }
                    
                    
                } catch (SQLException ex) {
                    Logger.getLogger(AddContact.class.getName()).log(Level.SEVERE, null, ex);
                }
                 
                return contacts;       
    
    }
    
    public void selectProfileImage(){
    
     JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select an Image");

        // Filter: allow only images
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
                "Image Files (jpg, png, gif)", "jpg", "jpeg", "png", "gif");
        chooser.setFileFilter(filter);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            ImageIcon icon = new ImageIcon(file.getAbsolutePath());

            // Optional: scale image to fit label
            profileImage = icon.getImage().getScaledInstance(255, 400, Image.SCALE_SMOOTH);
            iconImage = icon.getImage().getScaledInstance(25, 30, Image.SCALE_SMOOTH);
            
            imageContainer.setIcon(new ImageIcon(profileImage));
        }
        
    }

    @Override
    public void addRelative(Contact c, String relation) {
        for (Relative r : relativesList) {
            System.out.println(r.getContact().getId()+" =? "+c.getId());
            if(r.getContact().getId()==c.getId()){
                JOptionPane.showConfirmDialog(this,"Contact already set as relative","Error",JOptionPane.DEFAULT_OPTION,JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        Relative rel=new Relative(c,relation);
        relativesList.add(rel);
        RelativePanel rp=new RelativePanel(c,relation);
        rp.getRemoveButton().addActionListener(e->{
                relativesPanel.remove(rp);
                relativesList.remove(rel);
                updateForm();
            });
        relativesPanel.add(rp);
        updateForm();
    }

 public void updateForm(){
     this.pack();
     this.invalidate();
     this.getContentPane().repaint();
 }
    
    
    

}

