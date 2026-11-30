package selectionsort;

import java.util.ArrayList;
import java.util.Arrays;

public class BucketSort 
{
	public static void bucketSort(int[] array, int numberOfBuckets)
	{
		ArrayList<ArrayList<Integer>> buckets = new ArrayList<ArrayList<Integer>>();
		
		for (int i = 0; i < 10; i++)
		{
			buckets.add(new ArrayList<Integer>());
		}
		
		int max = array[0];
		for(int i = 0; i < array.length; i++)
		{
			if(array[i] > max)
				max = array[i];
		}
		
		//bucketization
		for (int i = 0; i < array.length; i++)
		{
			int bucketIndex = (int)Math.floor((array[i]*numberOfBuckets) / (max + 1));
			buckets.get(bucketIndex).add(array[i]);
		}
		
		for (ArrayList<Integer> buck: buckets)
		{
			RadixSortAL.radixSort(buck);
		}
		
		int copyBackIndex = 0;
		for(ArrayList<Integer> buck: buckets)
		{
			for(int i = 0; i < buck.size(); i++)
			{
				array[copyBackIndex] = buck.get(i);
				copyBackIndex++;
			}
		}
	}

	public static void main(String[] args) 
	{
		int[] array = {4, 2, 7, 10, 32, 22, 14, 5, 26, 701, 824};		
		System.out.println("UNSORTED ARRAY: " + Arrays.toString(array));
		bucketSort(array, 10);
		System.out.println("SORTED ARRAY: " + Arrays.toString(array));
	}

}
