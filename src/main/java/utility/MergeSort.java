package utility;

import model.Employee;
import java.util.ArrayList;
//implements a recursive Merge Sort algorithm to sort employe records alphabetically by first name.
//Merge sort is a divide-and-conquer algorithm with o (n log n) time complexity.

public class MergeSort {

//Recursively divides the list into smaller sublists.
// until eaach sublist contains one element.
// @param employees list of employees to be sorted.    

    public static void mergeSort(ArrayList<Employee> employees) {
        
        //Base the midle already sorted.
        if (employees.size() <= 1) {
            return;
        }
        //Find the midle index
        int mid = employees.size() / 2;
        
        //Temporary lists for left and right halves
        ArrayList<Employee> left = new ArrayList<>();
        ArrayList<Employee> right = new ArrayList<>();
        
        //copy first half into left list
        for (int i = 0; i < mid; i++) {
            left.add(employees.get(i));
        }
        //copy second half into right list
        for (int i = mid; i < employees.size(); i++) {
            right.add(employees.get(i));
        }
        //Recusive calls
        mergeSort(left);
        mergeSort(right);
        //Merge sorted halves
        merge(employees, left, right);
    }

    //Merges two sorted list into a single sorted list
    //@param employees Result list
    //@param left left sublist
    //@param right right sublist
    private static void merge(
            ArrayList<Employee> employees,
            ArrayList<Employee> left,
            ArrayList<Employee> right) {

        int i = 0;
        int j = 0;
        int k = 0;
        //Compare and merge employee first names
        while (i < left.size() && j < right.size()) {

            if (left.get(i).getFirstName()
                    .compareToIgnoreCase(
                            right.get(j).getFirstName()) <= 0) {

                employees.set(k++, left.get(i++));
            } else {

                employees.set(k++, right.get(j++));
            }
        }
        //copy remaining elements from left side
        while (i < left.size()) {
            employees.set(k++, left.get(i++));
        }
        //copy remaining elements from right side
        while (j < right.size()) {
            employees.set(k++, right.get(j++));
        }
    }
}