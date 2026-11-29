package binarysearch;

public class BinarySearch 
{
	public static int binarySearch(int [] arr, int key)
	{
		int low = 0;
		int high = arr.length - 1;
		
		while (low <= high)
		{
			int mid = (low + high) / 2;
			
			if (key < arr[mid])
			{
				high = mid - 1;
			}
			else if (key > arr[mid])
			{
				low = mid + 1;
			}
			else return mid;
		}
		return -1;
	}

	public static void main(String[] args) 
	{
		int [] array = {1, 2, 3, 4, 5, 6, 7, 8, 9};
		
		int index = binarySearch(array, 7);
		
		if (index >= 0)
			System.out.println("The item is found at " + index);
		else
			System.out.println("The item is not found");
	}

}
