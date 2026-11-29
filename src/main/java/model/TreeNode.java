/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author yheyc
 * Represents a single node within the BINARY Search Tree
 * Each node stores an Employee object and references to left and right child nodes.
 */
public class TreeNode {
   // Employee record stored in the node
    Employee employee;
//references to child nodes
    TreeNode left;
    TreeNode right;
    //Creates a new tree node containing an employee
    //@param employee object stored in the node
     
 
    public TreeNode(Employee employee) {

        this.employee = employee;

        left = null;
        right = null;

    }
}
