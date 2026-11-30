package node;

public class SinglyLinkedList 
{
	private Node head;
	private Node tail;
	
	public SinglyLinkedList()
	{
		head = null;
		tail = null;
	}
	
	public Node getHead()
	{
		return head;
	}
	
	public Node getTail()
	{
		return tail;
	}
	
	public void append(Node newNode)
	{
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			tail.next = newNode;
			tail = newNode;
		}
	}
	
	public void prepend(Node newNode)
	{
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			newNode.next = head;
			head = newNode;
		}
	}
	
	public void insertAfter(Node curNode, Node newNode)
	{
		if(head == null)
		{
			head = newNode;
			tail = newNode;
		}
		
		else if (curNode == tail)
		{
			tail.next = newNode;
			tail = newNode;
		}
		else
		{
			newNode.next = curNode.next;
			curNode.next = newNode;
		}
	}
}
