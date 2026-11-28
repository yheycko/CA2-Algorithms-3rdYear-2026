/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

import model.Employee;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


/**
 *
 * @author yheyc
 * File Manager class responsible for loading employee
 * records from the CSV data file
 * The file is read line by line and converted into
 * Employee objects which are stored inside an ArrayList.
 */
public class FileManager {
    
    
    //Loads employee data from the specified file.
    public static ArrayList<Employee> loadEmployees(String fileName) {
        
        //collection used to store loaded  employee
        ArrayList<Employee> employees =
                new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            br.readLine(); // Skip header 
          
            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length >= 9) {

                    Employee employee =
                            new Employee(
                                    parts[0].trim(),
                                    parts[1].trim(),
                                    parts[2].trim(),
                                    parts[3].trim(),
                                    Double.parseDouble(parts[4].trim()),
                                    parts[5].trim(),
                                    parts[6].trim(),
                                    parts[7].trim(),
                                    parts[8].trim()
                            );

                    employees.add(employee);
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Error reading file: "
                    + e.getMessage());

        }
     //returns loaded employee records
        return employees;
    }
}
    

