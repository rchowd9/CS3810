package node;

public class Stack 
{
	private SinglyLinkedList stack;
	
	public Stack()
	{
		stack = new SinglyLinkedList();
	}
	
	public void push(int item)
	{
		stack.prepend(new Node(item));
	}
	
	public int pop()
	{
		int removedItem = stack.getHead().data;
		stack.removeAfter(null);
		return removedItem;
	}
	
	public int peek()
	{
		return stack.getHead().data;
	}
	
	public boolean isEmpty()
	{
		if (stack.getHead() == null)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public int getLength()
	{
		return stack.getLength();
	}
}
