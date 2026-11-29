package participationassignment2;

public class ParticipationAssignment2 
{
	public static int linearSearch(int[] n, int key)
	{
		for (int i = 0; i < n.length; i++)
		{
			if (n[i] == key)
				return i;
		}
		return -1;
	}

	public static void main(String[] args) 
	{
		int [] n = {5, 1, 3, 2, 4, 7, 8, 9};
		
		int index = linearSearch(n, 7);
		
		if (index >= 0)
			System.out.println("The item is found at " + index);
		else
			System.out.println("The item is not found");

	}

}
