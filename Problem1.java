package problem1;
import java.util.Scanner;

public class Problem1 
{
	
	public static int digitSum(int n)
	{
		if (n == 0)
			return 0;
		else
			return (n % 10) + digitSum(n / 10);
	}

	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Please enter a number: ");
		int n = scan.nextInt();
		
		System.out.println("The sum of the digits is: " + digitSum(n));
		
	}

}
