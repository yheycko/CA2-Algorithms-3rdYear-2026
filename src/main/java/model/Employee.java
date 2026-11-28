/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author yheyc
 * Employee model class.
 * Stores employee information loaded from the data file
 * and provides getter methods to access employee details.
 * This class is used by the sorthing, searching and binary tree components of the application
 */
public class Employee {
    
     //Employee personal information
    private String firstName;
    private String lastName;
    private String gender;
    private String email;
    //Employee work-related information
    private double salary;
    private String department;
    private String position;
    private String jobTitle;
    private String company;
    //Constructor used to create an Employee object.
    public Employee(
            String firstName,
            String lastName,
            String gender,
            String email,
            double salary,
            String department,
            String position,
            String jobTitle,
            String company) {
    
    //Returns all the employees start with  firstName. LasName. Gender. Email. Salary. Departament. Position. JobTitle. and Company. 
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        this.salary = salary;
        this.department = department;
        this.position = position;
        this.jobTitle = jobTitle;
        this.company = company;
    }
    
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public String getFullName() {
    return firstName + " " + lastName;
}

    public String getDepartment() {
        return department;
    }

    public String getJobTitle() {
        return jobTitle;
    }
    
    public String getGender() {
    return gender;
}

public String getEmail() {
    return email;
}

public double getSalary() {
    return salary;
}

public String getPosition() {
    return position;
}

public String getCompany() {
    return company;
}
// Returns employee details in a formated string
    @Override
    public String toString() {

        return firstName + " "
                + lastName
                + " | "
                + department
                + " | "
                + jobTitle
                + " | "
                + company;
    }
}
 