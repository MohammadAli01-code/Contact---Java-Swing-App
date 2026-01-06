// 14

/*
    ContactManager is the main entry point for the contact manager application.
    It serves two main purposes:
        1.	Launching the GUI:
            o	Calls new MainContactViewer() to open the main window of the application.
            o	Optionally, new AddContact() can open the add-contact dialog directly (commented out).
        2.	Populating the database (fillDB() method):
            o	Inserts sample/random contacts into the database for testing.
            o	Generates random first, middle, last names, phone numbers, and email addresses.
            o	Uses DBManager to get a database connection and execute SQL INSERT statements.

*/

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ContactManager {

    public static void main(String[] args) {

        new MainContactViewer();
       // new AddContact();
        //fillDB();
    }

    public static void fillDB() {
        String query = "INSERT INTO contacts(fname,mname,lname,phone,email) VALUES(?,?,?,?,?)";
        DBManager contactdb = new DBManager();
        contactdb.setDatabase("agenda");
        String[] fnames = {
            "Ali",
            "Bilal",
            "Charbel",
            "Carla",
            "Celine",
            "Diala",
            "Elie",
            "Fadi",
            "Georges",
            "Hassan",
            "Iman",
            "Jad",
            "Karim",
            "Layla",
            "Maya",
            "Nour",
            "Omar",
            "Paul",
            "Quentin",
            "Rita",
            "Samar",
            "Toni",
            "Ursula",
            "Walid",
            "Xavier",
            "Yara",
            "Ziad"
        };
        String[] mnames = {
            "Fadi",
            "Karim",
            "Walid",
            "Toni",
            "Samir",
            "Naji",
            "Bilal",
            "Ziad",
            "Ralph",
            "Charbel",
            "Nadine",
            "Layla",
            "Samar",
            "Diala",
            "Hoda"
        };
        String[] lnames = {
            "Khoury",
            "Haddad",
            "Khalil",
            "Nassar",
            "Abi Ghanem",
            "AbiYounes",
            "Farah",
            "Saad",
            "Chamoun",
            "Bassil",
            "Hanna",
            "Dagher",
            "Suleiman",
            "ElAli",
            "Mokdad"
        };
        Connection con = contactdb.getConnection();
        for (int i = 0; i < 20; i++) {

            try {
                PreparedStatement st = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
                String fname = fnames[(int) (Math.random() * 15)],
                        mname = mnames[(int) (Math.random() * 15)],
                        lname = lnames[(int) (Math.random() * 15)];
                String email = fname + "." + lname + "@gmail.com";
                String phone = "03";
                for (int d = 0; d < 6; d++) {
                    phone += (int) (Math.random() * 10);
                }
                st.setNString(1, fname);
                st.setNString(2, mname);
                st.setNString(3, lname);
                st.setNString(4, phone);
                st.setNString(5, email);
                st.executeUpdate();

                ResultSet ids = st.getGeneratedKeys();
                ids.next();
                int id = ids.getInt(1);
                System.out.println("the auto generated id is " + id);

            } catch (SQLException ex) {
                Logger.getLogger(AddContact.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }
}
