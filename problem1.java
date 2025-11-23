/*
* Line by line explanation for the solution to LeetCode Problem #653. Two Sum IV - Input is a BST
* CS 242 - Project #3
* - Safwan C
*/

import java.util.*;


 // Definition for a binary tree node. This class represents a single node in a binary search tree.
 
class TreeNode {
    int val;           // The value stored in this node
    TreeNode left;     // Reference to the left child node
    TreeNode right;    // Reference to the right child node
    
    // Default constructor creating an empty node
    TreeNode() {}
    
    // Constructor that initializes a node with a specific value
    TreeNode(int val) { 
        this.val = val; 
    }
    
    // Constructor that initializes a node with value and its children
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution1 {
    
    // Main method to find if there exists two elements in the BST that sum to k.
    // Uses a HashSet to track previously seen values as we traverse the tree.
     
    // @param root: The root node of the binary search tree
    // @param k: The target sum we're looking for
    // @return: true if a pair exists that sums to k, false otherwise

    public boolean findTarget(TreeNode root, int k) {
        // Initialize a HashSet to store values we've encountered during traversal
        // HashSet provides O(1) lookup time for checking complements
        Set<Integer> seen = new HashSet<>();
        
        // Call the recursive DFS helper function starting from root
        // Pass the current node, target k, and the set of seen values
        return dfs(root, k, seen);
    }
    
    
    //Depth-First Search helper method that recursively traverses the BST.
    // At each node, checks if the complement (k - current value) exists in the set.

    // @param node: The current node being examined
    // @param k: The target sum
    // @param seen: Set containing all values we've seen so far
    // @return true: if we find a valid pair, false otherwise

    private boolean dfs(TreeNode node, int k, Set<Integer> seen) {
        // Base case: if we've reached a null node (empty subtree), no pair found here
        if (node == null) {
            return false;
        }
        
        // Extract the current node's value for easier reference
        int value = node.val;
        
        // Calculate what value we need to pair with current value to reach target k
        int needed = k - value;
        
        // Check if the complementary value already exists in our set
        // If seen.contains(needed) is true, then we found our pair
        if (seen.contains(needed)) {
            return true;  // Found a valid pair that sums to k
        }
        
        // We haven't found the complement yet, so add current value to the set
        // This makes it available for future nodes to cross reference
        seen.add(value);
        
        // Recursively search the left subtree for a valid pair or recursively search the right subtree for a valid pair
        // If the || operator fails then left returns true, right won't be evaluated
        // If either subtree contains a valid pair, report up true to the caller
        return dfs(node.left, k, seen) || dfs(node.right, k, seen);
    }
}