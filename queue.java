package node;

public class queue 
{
	private SinglyLinkedList queue;
	
	public queue()
	{
		queue = new SinglyLinkedList();
	}
	
	public void enqueue(int item)
	{
		queue.append(new Node(item));
	}
	
	public int dequeue()
	{
		int dequeuedItem = queue.getHead().data;
		queue.removeAfter(null);
		return dequeuedItem;
	}
	
	public int peek()
	{
		return queue.getHead().data;
	}
	
	public boolean isEmpty()
	{
		if (queue.getHead() == null)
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
		return queue.getLength();
	}
}
