package selectionsort;

import java.util.Arrays;

public class QuickSort 
{
	public static int partition(int[] array, int low, int high)
	{
		int mid = (low + high) / 2;
		int pivot = array[mid];
		
		while(true)
		{
			while(array[low] < pivot)
				low++;
			
			while(array[high] > pivot)
				high--;
			
			if(low >= high)
			{
				break;
			}
			else
			{
				int temp = array[low];
				array[low] = array[high];
				array[high] = temp;
				
				low++;
				high--;
			}
		}
		return high;
	}
	
	public static void quickSort(int[] array, int low, int high)
	{
		if (low >= high)
			return;
		else
		{
			int lowEndIndex = partition(array, low, high);
			
			quickSort(array, low, lowEndIndex);
			quickSort(array, lowEndIndex + 1, high);
		}
	}

	public static void main(String[] args) 
	{
		int[] array = {4, 2, 7, 10, 32, 22, 14, 5, 26, 1};		
		System.out.println("UNSORTED ARRAY: " + Arrays.toString(array));
		quickSort(array, 0, array.length - 1);
		System.out.println("SORTED ARRAY: " + Arrays.toString(array));

	}

}
