import java.util.Scanner;

public class MiningProb 
{
	public static int diamondExtract(String mine)
	{
		int count = 0;
		int openBracket = 0;
		
		for (int i = 0; i < mine.length(); i++)
		{
			char c = mine.charAt(i);
			if (c == '<')
			{
				openBracket++;
			}
			else if (c == '>')
			{
				if (openBracket > 0)
				{
					openBracket--;
					count++;
				}
			}
		}
		return count;
	}

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the number of test cases: ");
		int numCases = sc.nextInt();
		sc.nextLine();
		
		for (int i = 0; i < numCases; i++)
		{
			String layoutMine = sc.nextLine();
			int diamCount = diamondExtract(layoutMine);
			System.out.println(diamCount);
			
		}
	}

}
