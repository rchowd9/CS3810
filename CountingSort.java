package selectionsort;

import java.util.Arrays;

public class CountingSort 
{
	public static void countingSort(int[] A, int[] B, int n, int k)
	{
		int [] C = new int[k + 1];
		Arrays.fill(C, 0);
		
		for (int i = 0; i < n; i++)
		{
			C[A[i]] += 1;
		}
		
		for (int i = 1; i <= k; i++)
		{
			C[i] = C[i] + C[i - 1];
		}
		
		for (int i = n - 1; i >= 0; i--)
		{
			B[C[A[i]]-1] = A[i];
			C[A[i]] -= 1;
		}
	}

	public static void main(String[] args) 
	{
		int[] A = { 0, 1, 2, 2, 1, 0, 0, 2, 0, 1, 1, 0 };
		int n = A.length;
		int [] B = new int[n];
		int k = A[0];
		
		for (int i = 1; i < n; i++)
		{
			if(A[i] > k)
				k = A[i];
		}
		
		System.out.println("UNSORTED ARRAY: " + Arrays.toString(A));
		countingSort(A, B, n, k);
		System.out.println("SORTED ARRAY: " + Arrays.toString(B));
	}

}
