package selectionsort;

import java.util.Arrays;

public class InsertionSort 
{
	public static void insertionSort(int[] array)
	{
		for(int i = 1; i < array.length; i++)
		{
			int j = i;
			while(j > 0 && array[j] < array[j - 1])
			{
				int temp = array[j];
				array[j] = array[j - 1];
				array[j - 1] = temp;
				
				j--;
			}
		}
	}

	public static void main(String[] args) 
	{
		int[] array = {4, 2, 7, 10, 32, 22, 14, 5, 26, 1};
		
		System.out.println("UNSORTED ARRAY: " + Arrays.toString(array));
		insertionSort(array);
		System.out.println("SORTED ARRAY: " + Arrays.toString(array));
	}

}
