/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 import model.Employee;
 import utility.FileManager;
 import java.util.ArrayList;
 import view.ConsoleView;
 import utility.MergeSort;
 import utility.BinarySearch;
 import java.util.Scanner;
 import model.BinaryTree;
/**
 *
 * @author yheyc
 * Main class responsible for running the Employee
 * Management System application.
 */
 
 public class Main {

 public static void main(String[] args) {
     
        // Load employee records from the data file
        
        ArrayList<Employee> employees =
                FileManager.loadEmployees("employees.txt");
        
        //Sort employee records alphabetically
        //using recursive Merge sort
        
        MergeSort.mergeSort(employees);
        
        //Display application menu
        ConsoleView view =
                new ConsoleView();

        int choice =
                view.showMenu();

        // OPTION 1 - DISPLAY all EMPLOYEE records
        if (choice == 1) {

            for (Employee employee : employees) {

                System.out.println(employee);
            }
        }
        /*
 * OPTION 2:
 * Sort and display employees
 */
if(choice == 2){

    MergeSort.mergeSort(employees);

    System.out.println(
            "\nEmployees Sorted Successfully!\n");

    for(Employee employee : employees){

        System.out.println(employee);

    }
}

        // OPTION 3 - SEARCH EMPLOYEE using recursive Binary Search
        if (choice == 3) {

            Scanner scanner =
                    new Scanner(System.in);

            System.out.print("Enter first name: ");

            String name =
                    scanner.nextLine();

            Employee result =
                    BinarySearch.binarySearch(
                            employees,
                            name,
                            0,
                            employees.size() - 1);

            if (result != null) {

                System.out.println(result);

            } else {

                System.out.println("Employee not found");
            }
        }

        // OPTION 4 - ADD a new EMPLOYEE records
        if (choice == 4) {

            String firstName =
                    view.getInput("First name: ");

            String lastName =
                    view.getInput("Last name: ");

            String gender =
                    view.getInput("Gender: ");

            String email =
                    view.getInput("Email: ");

            double salary =
                    Double.parseDouble(
                            view.getInput("Salary: "));

            String department =
                    view.getInput("Department: ");

            String position =
                    view.getInput("Position: ");

            String jobTitle =
                    view.getInput("Job Title: ");

            String company =
                    view.getInput("Company: ");

            Employee newEmployee =
                    new Employee(
                            firstName,
                            lastName,
                            gender,
                            email,
                            salary,
                            department,
                            position,
                            jobTitle,
                            company);

            employees.add(newEmployee);
            

            System.out.println(
                    "Employee Added Successfully!");

           System.out.println(newEmployee);
         
    }
        //OPTION 5: Create Binary Tree and display tree statistics
      if(choice == 5){

         BinaryTree tree =
            new BinaryTree();

           for(Employee employee : employees){

        tree.insert(employee);  

    }

        System.out.println(
             "Binary Tree Created Successfully!");
        System.out.println(
                "Height of Tree:"
                + tree.getHeight());
        System.out.println(
                "Total Nodes:"
                + tree.countNodes());
        
         System.out.println(
        "\nLevel Order Traversal:");

     tree.levelOrderTraversal();
               

       }
    }
}
 