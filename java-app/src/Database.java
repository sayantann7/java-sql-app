import java.sql.*;

public class Database
{
    private String url = "jdbc:mysql://localhost:3306/java_app";
    private String uname = "sayantan";
    private String pass = "sayantan";
    Connection con;

    public Database()
    {
        try{
            con = DriverManager.getConnection(url,uname,pass);
        }catch(SQLException e) {
            System.out.println("Error connecting to DataBase : "+e.getMessage());
        }
    }
}
