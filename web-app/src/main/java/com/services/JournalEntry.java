package com.services;

import java.sql.*;
import java.util.ArrayList;

public class JournalEntry
{
    public String entryID;
    public String userID;
    public String title;
    public String content;
    static Database db = new Database();
    static int noOfEntries = 0;

    public JournalEntry(String entryID, String userID, String title, String content)
    {
        this.entryID = entryID;
        this.userID = userID;
        this.title = title;
        this.content = content;
    }

    public void displaySingleEntry(){
        try{
            User author = User.userDetails(userID);
            System.out.println("Entry ID : "+entryID);
            System.out.println("Created By : "+author.name);
            System.out.println("Title : "+title);
            System.out.println("Content : "+content);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static public void displaySingleEntry(JournalEntry entry)
    {
        try{
            User author = User.userDetails(entry.userID);
            System.out.println("Entry ID : "+entry.entryID);
            System.out.println("Created By : "+author.name);
            System.out.println("Title : "+entry.title);
            System.out.println("Content : "+entry.content);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static public void displayMultipleEntries(ArrayList<JournalEntry> entries)
    {
        try{
            for(JournalEntry entry : entries){
                User author = User.userDetails(entry.userID);
                System.out.println("------------------------------");
                System.out.println("Entry ID : "+entry.entryID);
                System.out.println("Created By : "+author.name);
                System.out.println("Title : "+entry.title);
                System.out.println("Content : "+entry.content);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static public JournalEntry fetchbyID(String entryID) throws Exception
    {
        Statement st = db.con.createStatement();
        String query = "select * from journalentry where entryID = '"+entryID+"'";
        st.executeQuery(query);
        ResultSet rs = st.getResultSet();
        if(rs.next()){
            String userID = rs.getString("userID");
            String title = rs.getString("title");
            String content = rs.getString("content");
            JournalEntry newEntry = new JournalEntry(entryID,userID,title,content);
            return newEntry;
        }
        return null;
    }

    static public JournalEntry fetchByTitle(String title) throws Exception
    {
        Statement st = db.con.createStatement();
        String query = "select * from journalentry where title like '%"+title+"%'";
        st.executeQuery(query);
        ResultSet rs = st.getResultSet();

        if(rs.next()){
            String userID = rs.getString("userID");
            String entryID = rs.getString("entryID");
            String content = rs.getString("content");
            JournalEntry foundEntry = new JournalEntry(entryID,userID,title,content);
            return foundEntry;
        }

        return null;
    }

    static public JournalEntry fetchByContent(String content) throws Exception
    {
        Statement st = db.con.createStatement();
        String query = "select * from journalentry where content like '%"+content+"%'";
        st.executeQuery(query);
        ResultSet rs = st.getResultSet();

        if(rs.next()){
            String userID = rs.getString("userID");
            String entryID = rs.getString("entryID");
            String title = rs.getString("title");
            JournalEntry foundEntry = new JournalEntry(entryID,userID,title,content);
            return foundEntry;
        }

        return null;
    }

    static public ArrayList<JournalEntry> fetchByUserID(String userID) throws Exception
    {
        Statement st = db.con.createStatement();
        String query = "select * from journalentry where userID = '"+userID+"'";
        st.executeQuery(query);
        ResultSet rs = st.getResultSet();

        ArrayList<JournalEntry> entries = new ArrayList<>();

        while(rs.next()){
            String entryID = rs.getString("entryID");
            String title = rs.getString("title");
            String content = rs.getString("content");
            JournalEntry userEntry = new JournalEntry(entryID,userID,title,content);
            entries.add(userEntry);
        }
        return entries;
    }

    static public ArrayList<JournalEntry> fetchByUserIDWithDate(String userID, String startDate, String endDate) throws Exception
    {
        Statement st = db.con.createStatement();
        String query = "select * from journalentry where userID = '"+userID+"' and createdAt between '"+startDate+"' and '"+endDate+"'";
        st.executeQuery(query);
        ResultSet rs = st.getResultSet();

        ArrayList<JournalEntry> entries = new ArrayList<>();

        while(rs.next()){
            String entryID = rs.getString("entryID");
            String title = rs.getString("title");
            String content = rs.getString("content");
            JournalEntry userEntry = new JournalEntry(entryID,userID,title,content);
            entries.add(userEntry);
        }
        return entries;
    }

    static public void deletebyID(String entryID) throws Exception
    {
        Statement st = db.con.createStatement();
        String delSql = "delete from journalentry where entryID = '"+entryID+"'";
        boolean status = st.execute(delSql);
    }

    static public JournalEntry createEntry(String entryID, String userID, String title, String content) throws Exception
    {
        Statement st = db.con.createStatement();

        String createEntryrSql = "insert into journalentry (entryID, userID, title, content) values (?, ?, ?, ?)";
        PreparedStatement ps = db.con.prepareStatement(createEntryrSql);
        ps.setString(1,entryID);
        ps.setString(2,userID);
        ps.setString(3,title);
        ps.setString(4,content);
        ps.execute();
        JournalEntry createdEntry = new JournalEntry(entryID,userID,title,content);
        noOfEntries++;
        return createdEntry;
    }
}
