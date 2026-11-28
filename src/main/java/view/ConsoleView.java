package view;

import java.util.Scanner; 
 /** 
  * Responsible for displaying the user interface and collecting user input from the console.
  * This class represents the view component of the MVC architecture.
 */

public class ConsoleView {
    //Scanner object used for keyboard input
    private Scanner scanner = new Scanner(System.in);
    /**
     * Display a message and collects user input.
     * @param message Prompt displayed to the user
     * @return User input as a String
     */
 public String getInput(String message){

    System.out.print(message);

    return scanner.nextLine();

}  
    /**
     * Display the main application menu.
     * 
     * @return Selected menu option
     */
    public int showMenu() {

        System.out.println();
        System.out.println("===============================");
        System.out.println("Employee Management System");
        System.out.println("===============================");
        System.out.println("1. Display Employees");
        System.out.println("2. Sort Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Add Employee");
        System.out.println("5. Create Binary Tree");
        System.out.println("6. Exit");
        System.out.print("Choice: ");

        return scanner.nextInt();
    }
}