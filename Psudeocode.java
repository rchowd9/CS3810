package psudeocode;

public class Psudeocode 
{

	public static void main(String[] args) 
	{
		int [] a = {13, 7, 45, -3, 92, 17};
		int max = a[0];
		for (int i = 0; i < a.length; i++)
		{
			if (a[i] > max)
			{
				max = a[i];
			}
		}
		System.out.println(max);

	}

}
