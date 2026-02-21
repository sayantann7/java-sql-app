package com.services;

import java.sql.*;

public class User
{
	public String userID;
    public String name;
    public String email;
    private String password;

    public User(String userID, String name, String email, String password)
    {
        this.name = name;
        this.userID = userID;
        this.email = email;
        this.password = password;
    }

    public void display(){
        System.out.println("User ID : "+userID);
        System.out.println("Name : "+name);
        System.out.println("Email : "+email);
    }

    static public User signIn(String userID, String password) throws Exception
    {
        Database db = new Database();
        Statement st = db.con.createStatement();
        String query = "select * from user where userID = "+userID+" and password = "+password;
        st.execute(query);
        ResultSet rs = st.getResultSet();
        if(rs.next())
        {
            String signInuserID = rs.getString("userID");
            String signInName = rs.getString("name");
            String signInEmail = rs.getString("email");
            String signInPassword = rs.getString("password");
            User signedInUser = new User(signInuserID,signInName,signInEmail,signInPassword);
            return signedInUser;
        }else
        {
            return null;
        }
    }

    static public User signUp(String userID, String name, String email, String password) throws Exception
    {
        Database db = new Database();
        Statement st = db.con.createStatement();

        String userAccquery = "select * from user where userID = "+userID+" and password = "+password;
        st.execute(userAccquery);
        ResultSet rs = st.getResultSet();
        if(rs.next() && rs.getString("userID").equals(userID) && rs.getString("password").equals(password))
        {
            User signedInUser = new User(userID,name,email,password);
            return signedInUser;
        }

        String userIDQuery = "select * from user where userID = "+userID;
        st.execute(userIDQuery);
        rs = st.getResultSet();
        if(rs.next())
        {
            throw new Exception("UserID is already taken!");
        }

        String createUserSql = "insert into user values (?,?,?,?)";
        PreparedStatement ps = db.con.prepareStatement(createUserSql);
        ps.setString(1,userID);
        ps.setString(2,name);
        ps.setString(3,email);
        ps.setString(4,password);
        ps.execute();
        User createdUser = new User(userID,name,email,password);
        return createdUser;
    }

    static public User userDetails(String userID) throws Exception
    {
        Database db = new Database();
        Statement st = db.con.createStatement();
        String userIDQuery = "select * from user where userID = "+userID;
        st.execute(userIDQuery);
        ResultSet rs = st.getResultSet();
        rs = st.getResultSet();
        if(!rs.next())
        {
            throw new Exception("User not found!");
        }
        String name = rs.getString("name");
        String email = rs.getString("email");
        String password = rs.getString("password");
        User user = new User(userID,name,email, password);
        return user;
    }
}
