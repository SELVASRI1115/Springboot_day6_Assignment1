package com.day6assignment1.dao;

import java.sql.Connection; 
import java.sql.PreparedStatement; 
import java.sql.ResultSet; 
import java.util.ArrayList; 
import java.util.List; 
import com.day6assignment1.models.Bug; 
import com.day6assignment1.util.DBUtil; 

public class BugDAO { 
    public void insertBug(Bug bug) { 
        try { 
            Connection con = DBUtil.getConnection(); 
            PreparedStatement ps = con.prepareStatement( "INSERT INTO bugs(title,severity,assigned_to,status) VALUES(?,?,?,?)"); 
            ps.setString(1, bug.getTitle()); 
            ps.setString(2, bug.getSeverity()); 
            ps.setString(3, bug.getAssignedTo()); 
            ps.setString(4, bug.getStatus()); 
            ps.executeUpdate(); 
            System.out.println("Bug Inserted Successfully"); 
        } 
        catch(Exception e) { 
            e.printStackTrace(); 
        } 
    } 
    public List<Bug> getAllBugs() { 
        List<Bug> bugs = new ArrayList<>(); 
        try { 
            Connection con = DBUtil.getConnection(); 
            PreparedStatement ps = con.prepareStatement( "SELECT * FROM bugs"); 
            ResultSet rs = ps.executeQuery(); 
            while(rs.next()) { 
                Bug bug = new Bug( rs.getInt("id"), rs.getString("title"), rs.getString("assigned_to"), rs.getString("severity"), rs.getString("status")); 
                bugs.add(bug); 
            } 
        } 
        catch(Exception e) { 
            e.printStackTrace(); 
        } 
        return bugs; 
    } 
    public void updateStatus(int id, String status) { 
        try { 
            Connection con = DBUtil.getConnection(); 
            PreparedStatement ps = con.prepareStatement( "UPDATE bugs SET status=? WHERE id=?"); 
            ps.setString(1, status);
            ps.setInt(2, id); 
            ps.executeUpdate(); 
            System.out.println("Status Updated"); 
        }
        catch(Exception e) {
             e.printStackTrace(); 
            } 
        } public void deleteBug(int id) { 
            try {
                Connection con = DBUtil.getConnection(); 
                PreparedStatement ps = con.prepareStatement( "DELETE FROM bugs WHERE id=?"); 
                ps.setInt(1, id); 
                ps.executeUpdate(); 
                System.out.println("Bug Deleted"); 
            } 
            catch(Exception e) { 
                e.printStackTrace(); 
            } 
        } 
    }
