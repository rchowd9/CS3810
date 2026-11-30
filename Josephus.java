package node;
import java.util.Scanner;

public class Josephus 
{
	public static int josephus(int n, int m)
	{
		queue q = new queue();
		for (int i = 1; i <= n; i++)
		{
			q.enqueue(i);
		}
		
		while (q.getLength() > 1)
		{
			for(int i = 1; i <= m; i++)
			{
				int item = q.dequeue();
				if (i != m)
				{
					q.enqueue(item);
				}
				else
				{
					System.out.println("Removed child " + item);
				}
			}
		}
		return q.dequeue();
	}
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		int n,m;
		
		System.out.println("Enter the number of children: ");
		n = scan.nextInt();
		
		System.out.println("Enter the magic number: ");
		m = scan.nextInt();
		
		System.out.println("The winnner is " + josephus(n, m));
	}
}
