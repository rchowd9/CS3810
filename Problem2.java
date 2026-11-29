package problem1;
import java.util.Scanner;

public class Problem2 
{
	public static int power(int a, int b)
	{
		if (b == 0)
			return 1;
		else if (b == 1)
			return a;
		else
			return a * power(a, b - 1);
	}

	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Please enter a value for a: ");
		int a = scan.nextInt();
		
		System.out.println("Please enter a value for b: ");
		int b = scan.nextInt();
		
		System.out.println("The power of this function is: " + power(a,b));
	}

}
