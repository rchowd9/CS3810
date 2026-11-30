package node;

public class QueueDemo 
{

	public static void main(String[] args) 
	{
		queue q = new queue();
		
		for (int i = 1; i < 10; i++)
		{
			q.enqueue(i);
		}
		
		while(!q.isEmpty())
		{
			System.out.print(q.dequeue() + " ");
		}
		System.out.println();
	}

}
