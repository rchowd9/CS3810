package nodeDL;

public class nodeDL 
{
	public int data;
	public nodeDL next;
	public nodeDL prev;
	
	public nodeDL(int newData)
	{
		data = newData;
		next = null;
		prev = null;
	}
}
