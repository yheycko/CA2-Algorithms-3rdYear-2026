/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.LinkedList;
import java.util.Queue;
/**
 *
 * @author yheyc
 * Implements a Binary Search Tree (BST) for storing 
 * Employee objects based on employee first names.
 * Provides functionality for:
 * -Inserting employee records
 * -calculating tree height
 * -counting total tree nodes
 */
public class BinaryTree {
    //Root node of the binary tree
    private TreeNode root;
    //create an empty binary tree.
    public BinaryTree() {

        root = null;

    }
    //Inserts an employee into the binary tree.
    //@param employee object to insert
    public void insert(Employee employee) {

        root = insertRec(root, employee);

    }
    //Recursive  insertion method.
    //Employees are organised alphabetically using the first name as the comparasion key.
    //@param root current tree node
    //@param employee Employee being inserted
    //@return Update tree node
    private TreeNode insertRec(
            TreeNode root,
            Employee employee) {
    //Insert into left subtree
        if (root == null) {

            return new TreeNode(employee);
    
        }
    //Insert into left subtree
        if (employee.getFirstName()
                .compareToIgnoreCase(
                        root.employee.getFirstName()) < 0) {

            root.left =
                    insertRec(
                            root.left,
                            employee);
    //Insert into right subtree
        } else {

            root.right =
                    insertRec(
                            root.right,
                            employee);
        }
    
  
        return root;
    }
    //Returns the height of the binary tree
    //@return tree height
    public int getHeight() {

        return getHeightRec(root);

    }
    //Recusive method for calculating tree height
    //@param node current node
    //@return Height value
    private int getHeightRec(TreeNode node) {

        if (node == null) {

            return 0;

        }

        int leftHeight =
                getHeightRec(node.left);

        int rightHeight =
                getHeightRec(node.right);

        return Math.max(
                leftHeight,
                rightHeight) + 1;
    }
    //Counts the total number of nodes in the binary tree.
    //@return total node count
    public int countNodes() {

        return countNodesRec(root);

    }
    //Recursive node counting method
    //@param node current node
    //@return Number of nodes
    private int countNodesRec(TreeNode node) {

        if (node == null) {

            return 0;

        }

        return 1
                + countNodesRec(node.left)
                + countNodesRec(node.right);
    }

/**
 * Displays employees using level order traversal.
 */
public void levelOrderTraversal() {

    if (root == null) {

        return;
    }

    Queue<TreeNode> queue =
            new LinkedList<>();

    queue.add(root);

    while (!queue.isEmpty()) {

        TreeNode current =
                queue.poll();

        System.out.println(
                current.employee);

        if (current.left != null) {

            queue.add(current.left);
        }

        if (current.right != null) {

            queue.add(current.right);
        }
    }
  }
}

   