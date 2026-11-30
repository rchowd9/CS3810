package nodeDL;
// Looked up a google search on inserting a node before an item

public class DoublyLinkedList 
{
	private nodeDL head;
	private nodeDL tail;
	
	public DoublyLinkedList()
	{
		head = null;
		tail = null;
	}
	
	public nodeDL getHead()
	{
		return head;
	}
	
	public nodeDL getTail()
	{
		return tail;
	}
	
	public void append(nodeDL newNode)
	{
		if (head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;
		}
	}
	
	public void prepend(nodeDL newNode)
	{
		if (head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else
		{
			newNode.next = head;
			head.prev = newNode;
			head = newNode;
		}
	}
	
	public void insertAfter(nodeDL curNode, nodeDL newNode)
	{
		if (head == null)
		{
			head = newNode;
			tail = newNode;
		}
		else if (curNode == tail)
		{
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;
		}
		else
		{
			nodeDL sucNode = curNode.next;
			curNode.next = newNode;
			sucNode.prev = newNode;
			newNode.prev = curNode;
			newNode.next = sucNode;
		}
	}
	
	public void remove(nodeDL curNode)
	{
		nodeDL predNode = curNode.prev;
		nodeDL sucNode = curNode.next;
		
		if (predNode != null)
		{
			predNode.next = sucNode;
		}
		if (sucNode != null)
		{
			tail = predNode;
		}
		if (predNode == null)
		{
			head = sucNode;
		}
		
		if (sucNode == null)
		{
			tail = predNode;
		}
	}
	
	public void forwardTraversal()
	{
		nodeDL curNode = head;
		while (curNode != null)
		{
			System.out.print(curNode.data + "->");
			curNode = curNode.next;
		}
		System.out.println();
	}
	
	public void reverseTraversal()
	{
		nodeDL curNode = tail;
		while (curNode != null)
		{
			System.out.print(curNode.data + "->");
			curNode = curNode.prev;
		}
		System.out.println();
	}
	
	public void insertBefore(nodeDL curNode, nodeDL newNode)
	{
		if (head == null)
		{
			head = newNode;
			tail = newNode;
		}
		
		else if (head == curNode)
		{
			newNode.next = head;
			head = newNode;
		}
		else
		{
			nodeDL cur = head;
			while (cur.next != null && cur.next != curNode)
			{
				cur = cur.next;
			}
			if (cur.next == curNode)
			{
				newNode.next = curNode;
				cur.next = newNode;
			}
		}
	}
	
	public void removeAfter(nodeDL curNode)
	{
		
		if (curNode == null && head != null)
		{
		    nodeDL sucNode = head.next;
			head = sucNode;
			if (sucNode == null)
			{
				tail = null;
			}
		}
		
		else if (curNode.next != null)
		{
			nodeDL sucNode = curNode.next.next;
			curNode.next = sucNode;
			
			if (sucNode == null)
			{
				tail = curNode;
			}
		}
	}
	
	
}
