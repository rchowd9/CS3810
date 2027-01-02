/* binary search tree class */

import java.util.Queue;
import java.util.LinkedList;

class BinarySearchTree 
{
   private Node root; 
   
   // BST constructor
   public BinarySearchTree() 
   {
      root = null;
   }
   
   // method to return the tree root
   public Node getRoot() 
   {
      return root;
   }
   
   // method for searching a desired key in the BST
   public Node search(int desiredKey) 
   {
	   return searchRecurs(desiredKey, root);
   }
   
   private Node searchRecurs(int desiredKey, Node currentNode)
   {
	   if (currentNode == null)
	    {
			return null;
		}
		
		if (desiredKey == currentNode.key)
		{
			return currentNode;
		}
		
		if (desiredKey < currentNode.key)
		{
			return searchRecurs(desiredKey, currentNode.left);
		}
		
		else
		{
			return searchRecurs(desiredKey, currentNode.right);
		}
   }
   
   // method for inserting a node in the BST
   public void insert(Node node) 
   {
	   root = recursiveInsert(root, node);
   }
   
   private Node recursiveInsert(Node currentNode, Node nodeInsert)
   {
	   if (currentNode == null)
	   {
		   return nodeInsert;
	   }
	   
	   if (nodeInsert.key < currentNode.key)
	   {
		   currentNode.left = recursiveInsert(currentNode.left, nodeInsert);
	   }
	   
	   else
	   {
		   currentNode.right = recursiveInsert(currentNode.right, nodeInsert);
	   }
	   return currentNode;
   }
   
   
   // method for removing the first node found containing the desired key from the BST
   public boolean remove(int key) {
      Node parent = null;
      Node currentNode = root;
      
      // Search for the node.
      while (currentNode != null) {
         // Check if currentNode has a matching key.
         if (currentNode.key == key) {
            if (currentNode.left == null && currentNode.right == null) {
               if (parent == null) { // Node is root
                  root = null;
               }
               else if (parent.left == currentNode) { 
                  parent.left = null;
               }
               else {
                  parent.right = null;
               }
               return true; // Node found and removed
            }
            else if (currentNode.left != null && currentNode.right == null) {
               if (parent == null) { // Node is root
                  root = currentNode.left;
               }
               else if (parent.left == currentNode) {
                  parent.left = currentNode.left;
               }
               else {
                  parent.right = currentNode.left;
               }
               return true; // Node found and removed
            }
            else if (currentNode.left == null && currentNode.right != null) {
               if (parent == null) { // Node is root
                  root = currentNode.right;
               }
               else if (parent.left == currentNode) {
                  parent.left = currentNode.right;
               }
               else {
                  parent.right = currentNode.right;
               }
               return true; // Node found and removed
            }
            else {
               // Find successor (leftmost child of right subtree)
               Node successor = currentNode.right;
               while (successor.left != null) {
                  successor = successor.left;
               }
               currentNode.key = successor.key; // Copy successor to current node
               parent = currentNode;
               currentNode = currentNode.right; // Remove successor from right subtree
               key = successor.key;             // Loop continues with new key
            }
         }
         else if (currentNode.key < key) { // Search right
            parent = currentNode;
            currentNode = currentNode.right;
         }
         else { // Search left
            parent = currentNode;
            currentNode = currentNode.left;
         }
      }
      return false; // Node not found
   }
   
   
   /*
    * Homework starts here
    */
    
   // method for returning the height of a node in the BST
   public int height(Node node) 
   {
	   if (node == null)
	   {
		   return -1;
	   }
	   int hieghtL = height(node.left);
	   int hieghtR = height(node.right);
	   return 1 + Math.max(hieghtL, hieghtR);
   }
   
   // BST traversal methods
   // preorder traversal and print 
   public void preorder(Node node) 
   {
	   if (node == null)
		   return;
	   System.out.print(node.key + " ");
	   preorder(node.left);
	   preorder(node.right);
   }
   
   // inorder traversal and print 
   public void inorder(Node node) 
   {
	   if (node == null)
			return;
		inorder(node.left);
		System.out.print(node.key + " ");
		inorder(node.right);
   }
   
   // postorder traversal and print
   public void postorder(Node node) 
   {
	   if (node == null)
			return;
		postorder(node.left);
		postorder(node.right);
		System.out.print(node.key + " ");
   }
   
   // levelorder traversal and print, you might need a recursive helper method for this
   public void levelorder(Node node) 
   {
	   if (node == null)
		   return;
	   Queue<Node> Q = new LinkedList<Node>();
		
		Q.add(node);
		
		while(!Q.isEmpty())
		{
			Node cur = Q.remove();
			System.out.print(cur.key + " ");
			
			if (cur.left != null)
			{
				Q.add(cur.left);
			}
			
			if (cur.right != null)
			{
				Q.add(cur.right);
			}
		}
   }
   
   // method to mirror the BST
   public void mirror() 
   {
	   root = mirror(root);
   }
   
   public Node mirror(Node node) 
   {
	   if (node == null)
	   {
		   return null;
	   }
	   
	   Node left = mirror(node.left);
	   Node right = mirror(node.right);
	   
	   node.left = right;
	   node.right = left;
	   
	   return node;
   }
   
   // method that returns the minimum in the BST search
   public int minimum() 
   {
	   if (root == null)
	   {
		   
	   }
	   Node currentNode = root;
	   while (currentNode.left != null)
	   {
		   currentNode = currentNode.left;
	   }
	   return currentNode.key;
   }
   
   // method that returns the maximum in the BST search
   public int maximum() 
   {
	   if (root == null)
	   {
		   
	   }
	   Node currentNode = root;
	   while (currentNode.right != null)
	   {
		   currentNode = currentNode.right;
	   }
	   return currentNode.key;
   }
   
   // method which returns the predecessor node of a given node
   public Node predecessor(Node node) 
   {
	   if (node == null)
	   {
		   return null;
	   }
	   
	   if (node.left != null)
	   {
		   Node currentNode = node.left;
		   while (currentNode.right != null)
		   {
			   currentNode = currentNode.right;
		   }
		   return currentNode;
	   }
	   
	   else
	   {
		   Node currentNode = root;
		   Node pred = null;
		   while (currentNode != null && currentNode.key != node.key)
		   {
			   if (node.key > currentNode.key)
			   {
				   pred = currentNode;
				   currentNode = currentNode.right;
			   }
			   else
			   {
				   currentNode = currentNode.left;
			   }
		   }
		   return pred;
	   }
   }
   
   // method which returns the successor node of a given node
   public Node successor(Node node) 
   {
	   if (node == null)
	   {
		   return null;
	   }
	   
	   if (node.right != null)
	   {
		   Node currentNode = node.right;
		   while (currentNode.left != null)
		   {
			   currentNode = currentNode.left;
		   }
		   return currentNode;
	   }
	   
	   else
	   {
		   Node currentNode = root;
		   Node succ = null;
		   while (currentNode != null && currentNode.key != node.key)
		   {
			   if (node.key < currentNode.key)
			   {
				   succ = currentNode;
				   currentNode = currentNode.left;
			   }
			   else
			   {
				   currentNode = currentNode.right;
			   }
		   }
		   return succ;
	   }
   }
   
}

