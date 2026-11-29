package selectionsort;

import java.util.Arrays;

public class MergeSort 
{
	public static void merge(int[] array, int i, int j, int k)
	{
		int mergedItems = k - i + 1;
		int[] mergedArray = new int[mergedItems];
		
		int leftPos = i;
		int rightPos = j + 1;
		int mergePos = 0;
		
		while(leftPos <= j && rightPos <= k)
		{
			if(array[leftPos] < array[rightPos])
			{
				mergedArray[mergePos] = array[leftPos];
				leftPos++;
			}
			
			else
			{
				mergedArray[mergePos] = array[rightPos];
				rightPos++;
			}
			
			mergePos++;
		}
		
		while (leftPos <= j)
		{
			mergedArray[mergePos] = array[leftPos];
			leftPos++;
			mergePos++;
		}
		
		while (rightPos <= k)
		{
			mergedArray[mergePos] = array[rightPos];
			rightPos++;
			mergePos++;
		}
		
		for(mergePos = 0; mergePos < mergedItems; mergePos++)
		{
			array[i + mergePos] = mergedArray[mergePos];
		}
	}
	
	public static void mergeSort(int[] array, int i, int k)
	{
		if(i < k)
		{
			int j = (i + k) / 2;
			
			mergeSort(array, i, j);
			mergeSort(array, j + 1, k);
			
			merge(array, i, j, k);
		}
	}

	public static void main(String[] args) 
	{
		int[] array = {4, 2, 7, 10, 32, 22, 14, 5, 26, 1};		
		System.out.println("UNSORTED ARRAY: " + Arrays.toString(array));
		mergeSort(array, 0, array.length - 1);
		System.out.println("SORTED ARRAY: " + Arrays.toString(array));
	}

}
