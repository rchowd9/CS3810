package binarysearchtree;
import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree 
{
	private Node root;
	
	public BinarySearchTree()
	{
		root = null;
	}
	
	public Node getRoot()
	{
		return root;
	}
	
	public Node search(int key)
	{
		Node curNode = root;
		while (curNode != null)
		{
			if(key == curNode.key)
			{
				return curNode;
			}
			
			else if (key < curNode.key)
			{
				curNode = curNode.left;
			}
			
			else
			{
				curNode = curNode.right;
			}
		}
		return null;
	}
	
	public Node searchR(int key, Node curNode)
	{
		if (curNode == null)
		{
			return null;
		}
		
		if (key == curNode.key)
		{
			return curNode;
		}
		
		if (key < curNode.key)
		{
			return searchR(key, curNode.left);
		}
		
		else
		{
			return searchR(key, curNode.right);
		}
	}
	
	public void insert(Node newNode)
	{
		if (root == null)
		{
			root = newNode;
		}
		else
		{
			Node curNode = root;
			while (curNode != null)
			{
				if(newNode.key < curNode.key)
				{
					if(curNode.left == null)
					{
						curNode.left = newNode;
						curNode = null;
					}
					else
					{
						curNode = curNode.left;
					}
				}
				else
				{
					if (curNode.right == null)
					{
						curNode.right = newNode;
						curNode = null;
					}
					else
					{
						curNode = curNode.right;
					}
				}
			}
		}
	}
	
	public void remove(int key)
	{
		Node parent = null;
		Node current = root;
		
		while(current != null)
		{
			if(current.key == key)
			{
				if(current.left == null && current.right == null)
				{
					if (parent == null)
					{
						root = null;
					}
					
					else if(parent.left == current)
					{
						parent.left = null;
					}
					else
					{
						parent.right = null;
					}
				}
				else if (current.left != null && current.right == null)
				{
					if (parent == null)
					{
						root = current.left;
					}
					else if(parent.left == current)
					{
						parent.left = current.left;
					}
					else
					{
						parent.right = current.left;
					}
				}
				
				else if (current.left == null && current.right != null)
				{
					if (parent == null)
					{
						root = current.right;
					}
					else if (parent.left == current)
					{
						parent.left = current.right;
					}
					else
					{
						parent.right = current.right;
					}
				}
				else
				{
					Node suc = current.right;
					while (suc.left != null)
					{
						suc = suc.left;
					}
					int succesorKey = suc.key;
					remove(suc.key);
					current.key = succesorKey;
				}
				return;
			}
			else if (current.key < key)
			{
				parent = current;
				current = current.right;
			}
			
			else
			{
				parent = current;
				current = current.left;
			}
		}
		return;
	}
	
	public void preorder(Node node)
	{
		if (node == null)
			return;
		System.out.print(node.key + " ");
		preorder(node.left);
		preorder(node.right);
	}
	
	public void inorder(Node node)
	{
		if (node == null)
			return;
		inorder(node.left);
		System.out.print(node.key + " ");
		inorder(node.right);
	}
	
	public void postorder(Node node)
	{
		if (node == null)
			return;
		postorder(node.left);
		postorder(node.right);
		System.out.print(node.key + " ");
	}
	
	public void levelorder(Node node)
	{
		Queue<Node> Q = new LinkedList<Node>();
		
		Q.add(node);
		while(node != null)
		{
			while(Q.element() != null)
			{
				Node item = Q.remove();
				System.out.print(item.key + " ");
				if(item.left != null)
				{
					Q.add(item.left);
				}
				if (item.right != null)
					Q.add(item.right);
			}
		}
	}
}
