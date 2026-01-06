// 1
import javax.swing.*;
import java.awt.*;
import java.sql.*;

/*
    Contact is a data model class that represents a single contact in the system.
    It stores all the information related to a contact:

        1.	ID (int) → unique identifier (usually from the database).
        2.	Name fields → first (fname), middle (mname), last (lname).
        3.	Phone number (phone) and email (email).
        4.	Profile icon (Image icon) → optional profile picture.

    It provides getter and setter methods to access or update each field and a toString() method for displaying the contact name.

*/

public class Contact {

    private int id;
    private String fname, mname, lname, phone, email;
    Image icon;

    public Contact(int id, String fname, String mname, String lname, String phone, String email, Image icon){
        this.id = id;
        this.fname = fname;
        this.mname = mname;
        this.lname = lname;
        this.phone = phone;
        this.email = email;
        this.icon = icon;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getFname() {
        return fname;
    }
    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getMname() {
        return mname;
    }
    public void setMname(String mname) {
        this.mname = mname;
    }

    public String getLname() {
        return lname;
    }
    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String toString(){
        if(id==-1) 
            return fname;
     return fname+" "+mname+" "+lname; 
    } 

    public Image getIcon() {
        return icon;
    }
    public void setIcon(Image icon) {
        this.icon = icon;
    }
}
