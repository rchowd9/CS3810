package selectionsort;
import java.util.Arrays;
import java.util.ArrayList;

public class RadixSort 
{
	public static int numberDigits(int n)
	{
		if(n == 0)
			return 1;
		
		int digits = 0;
		while(n != 0)
		{
			digits++;
			n /= 10;
		}
		return digits;
	}
	
	public static int maximumDigits(int[] array)
	{
		int maxDigits = 0;
		for(int i = 0; i < array.length; i++)
		{
			int digits = numberDigits(array[i]);
			if(digits > maxDigits)
				maxDigits = digits;
		}
		return maxDigits;
	}
	
	public static void radixSort(int[] array)
	{
		//create buckets
		ArrayList<ArrayList<Integer>> buckets = new ArrayList<ArrayList<Integer>>();
		
		for (int i = 0; i < 10; i++)
		{
			buckets.add(new ArrayList<Integer>());
		}
		
		int maxDigits = maximumDigits(array);
		
		int pow10 = 1;
		int copyBackIndex = 0;
		for(int digitIndex = 0; digitIndex < maxDigits; digitIndex++)
		{
			// bucketization
			for(int i = 0; i < array.length; i++)
			{
				int bucketIndex = (Math.abs(array[i]) / pow10) % 10;
				buckets.get(bucketIndex).add(array[i]);
			}
			
			//reconstruction
			copyBackIndex = 0;
			for(int i = 0; i < 10; i++)
			{
				ArrayList<Integer> bucket = buckets.get(i);
				
				for(int j = 0; j < bucket.size(); j++)
				{
					array[copyBackIndex] = bucket.get(j);
					copyBackIndex++;
				}
				bucket.clear();
			}
			pow10 *= 10;
		}
		
		ArrayList<Integer> positive = new ArrayList<Integer>();
		ArrayList<Integer> negative = new ArrayList<Integer>();
		
		for (int i = 0; i < array.length; i++)
		{
			if(array[i] > 0)
				positive.add(array[i]);
			else
				negative.add(array[i]);
		}
		
		int index = 0;
		
		for (int i = negative.size() - 1; i >=0; i--)
		{
			array[index] = negative.get(i);
			index++;
		}
		
		for (int i = 0; i < positive.size(); i++)
		{
			array[index] = positive.get(i);
			index++;
		}
	}

	public static void main(String[] args) 
	{
		int[] array = {4, 2, 7, 10, -32, 22, 14, 5, -26, 701, -824};		
		System.out.println("UNSORTED ARRAY: " + Arrays.toString(array));
		radixSort(array);
		System.out.println("SORTED ARRAY: " + Arrays.toString(array));
	}

}
