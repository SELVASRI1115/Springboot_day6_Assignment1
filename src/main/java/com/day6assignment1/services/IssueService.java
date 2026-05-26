package com.day6assignment1.services;

import java.util.ArrayList; 
import java.util.List; 

import com.day6assignment1.exceptions.EmptyTitleException; 
import com.day6assignment1.exceptions.InvalidSeverityException; 
import com.day6assignment1.models.Bug; 
import com.day6assignment1.models.Issue; 

public class IssueService { 
    private List<Issue> issues = new ArrayList<>(); 
public void addIssue(Issue issue) throws EmptyTitleException, InvalidSeverityException { 
    if(issue.getTitle() == null || issue.getTitle().trim().isEmpty()) { 
        throw new EmptyTitleException( "Title cannot be empty"); 
    } 
    if(issue instanceof Bug) { 
        Bug bug = (Bug) issue; 
        String severity = bug.getSeverity(); 
        if(!(severity.equalsIgnoreCase("Low") || severity.equalsIgnoreCase("Medium") || severity.equalsIgnoreCase("High"))) {
             throw new InvalidSeverityException( "Invalid Severity"); 
            }
        } 
        issues.add(issue); 
        System.out.println("Issue Added Successfully"); 
    } 
    public void displayAllIssues() { 
        for(Issue issue : issues) { 
            issue.displayDetails(); 
        } 
    } 
    public List<Issue> getIssuesByType(String type) {
        List<Issue> filtered = new ArrayList<>(); 
        for(Issue issue : issues) {
            if(issue.getType() .equalsIgnoreCase(type)) {
                filtered.add(issue); 
            } 
        } return filtered; 
    } 
}
