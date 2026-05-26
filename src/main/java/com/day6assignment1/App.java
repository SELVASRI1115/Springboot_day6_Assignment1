package com.day6assignment1;

import com.day6assignment1.dao.BugDAO; 
import com.day6assignment1.exceptions.EmptyTitleException; 
import com.day6assignment1.exceptions.InvalidSeverityException; 
import com.day6assignment1.models.Bug; 
import com.day6assignment1.models.Task; 
import com.day6assignment1.services.IssueService; 
import java.io.FileWriter; 
import java.util.Scanner; 
public class App {
     public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        IssueService service = new IssueService(); 
        BugDAO dao = new BugDAO(); 
        while(true) { 
            System.out.println("\n===== Bug Tracker Menu ====="); 
            System.out.println("1. Add Bug"); 
            System.out.println("2. Add Task"); 
            System.out.println("3. View All Issues"); 
            System.out.println("4. Update Bug Status"); 
            System.out.println("5. Delete Bug"); 
            System.out.println("6. Exit"); 
            System.out.print("Enter Choice: "); 
            int choice = sc.nextInt(); 
            sc.nextLine(); 
            try { 
                switch(choice) { 
                    case 1: System.out.print("Enter ID: "); 
                    int id = sc.nextInt(); 
                    sc.nextLine(); 
                    System.out.print("Enter Title: "); 
                    String title = sc.nextLine(); 
                    System.out.print("Assigned To: "); 
                    String assigned = sc.nextLine(); 
                    System.out.print("Severity: "); 
                    String severity = sc.nextLine(); 
                    System.out.print("Status: "); 
                    String status = sc.nextLine(); 
                    Bug bug = new Bug( id, title, assigned, severity, status); 
                    service.addIssue(bug); 
                    dao.insertBug(bug); 
                    break;
                    
                    case 2: System.out.print("Enter ID: ");
                     int tid = sc.nextInt(); 
                     sc.nextLine(); 
                     System.out.print("Enter Title: "); 
                     String ttitle = sc.nextLine(); 
                     System.out.print("Assigned To: "); 
                     String tassigned = sc.nextLine(); 
                     System.out.print("Estimated Hours: "); 
                     int hours = sc.nextInt(); 
                     Task task = new Task( tid, ttitle, tassigned, hours); 
                     service.addIssue(task); 
                     break; 
                     
                    case 3: service.displayAllIssues(); 
                    break; 
                    
                    case 4: System.out.print("Enter Bug ID: "); 
                    int uid = sc.nextInt(); 
                    sc.nextLine(); 
                    System.out.print("Enter New Status: "); 
                    String newStatus = sc.nextLine(); 
                    dao.updateStatus(uid, newStatus); 
                    break; 
                    
                    case 5: System.out.print("Enter Bug ID: ");
                    int did = sc.nextInt(); 
                    dao.deleteBug(did); 
                    break; 
                    
                    case 6: System.out.println("Exiting...");
                    System.exit(0); 
                    
                    default: System.out.println("Invalid Choice"); 
                } 
            } 
            catch(Exception e) { 
                System.out.println( "Error: " + e.getMessage()); 
                try { 
                    FileWriter fw = new FileWriter( "error.log", true); 
                    fw.write(e.getMessage() + "\n"); 
                    fw.close(); 
                } 
                
                catch(Exception ex) {
                     ex.printStackTrace(); 
                    } 
                } 
            } 
        } 
    }
