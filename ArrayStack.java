package stack;

public class ArrayStack 
{
	private int length;
	private int allocationSize;
	private int maxLength;
	private int[] array;
	
	public ArrayStack()
	{
		this(-1);
	}
	
	public ArrayStack(int maximumLength)
	{
		maxLength = maximumLength;
		allocationSize = 1;
		length = 0;
		array = new int[allocationSize];
	}
	
	public boolean push(int item)
	{
		if (length == maxLength)
		{
			return false;
		}
		
		if (length == allocationSize)
		{
			reSize();
		}
		
		array[length] = item;
		length++;
		return true;
	}

	private void reSize() 
	{
		int newSize = 0;
		if((allocationSize * 2 > maxLength) && maxLength != -1)
		{
			newSize = maxLength;
		}
		else
		{
			newSize = allocationSize * 2;
		}
		int [] newArray = new int[newSize];
		for (int i = 0; i < length; i++)
		{
			newArray[i] = array[i];
		}
		array = newArray;
		allocationSize = newSize;
	}
	
	public int pop()
	{
		length--;
		return array[length];
	}
	
	public int peek()
	{
		return array[length - 1];
	}
	
	public boolean isEmpty()
	{
		return length == 0;
	}
	
	public int getLength()
	{
		return length;
	}
}
