// 3
/*
    DBManager is a utility class that manages database connections for the application.

    It provides:
        1.	Connection management:
            o	Opens a MySQL connection when getConnection() is called.
            o	Closes and resets the connection via invalidate().

        2.	Database configuration:
            o	Fields for host, database name, username, password, and port.
            o	Setter methods allow changing these properties dynamically; each setter invalidates the connection so a new connection is created next time.
        
            3.	Error handling:
            o	Logs SQL and general exceptions when connecting.

*/


import java.sql.*;
import java.util.logging.*;

public class DBManager {
    private String host = "localhost";
    private String database = "agenda";
    private String user = "root";
    private String password = "";
    private int port = 3306;

    private Connection con;

    String url = "jdbc:mysql://" + host + ":" + port + "/" + database;

    public DBManager(String host, String database, String user, String password, int port){
        this.host = host;
        this.database = database;
        this.user = user;
        this.password = password;
        this.port = port;
    }

    public DBManager(){}

    public Connection getConnection() {
        
        try {
            if(con!=null && !con.isClosed()) return con;
            
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            con = DriverManager.getConnection(url, user, password);
        
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        return con;
        
    }

    public void invalidate(){
        try{
            if( con!=null) con.close();
        }catch (SQLException e){
           Logger.getLogger(DBManager.class.getName()).log(Level.SEVERE, null, e);
        }
        con = null;
    }

    public void setHost(String host) {
        this.host = host;
        invalidate();
    }
    public void setDatabase(String database) {
        this.database = database;
        invalidate();
    }
    public void setUser(String user) {
        this.user = user;
        invalidate();
    }
    public void setPassword(String password) {
        this.password = password;
        invalidate();
    }
    public void setPort(int port) {
        this.port = port;
        invalidate();
    }


    
}
