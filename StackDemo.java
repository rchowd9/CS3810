package node;
import java.util.Stack;

public class StackDemo 
{

	public static void main(String[] args) 
	{
		Stack<Character> stk2 = new Stack<Character>();
		
		String input = "Rayana";
		
		for (int i = 0; i < input.length(); i++)
		{
			stk2.push(input.charAt(i));
		}
		
		System.out.println("Print popped item " + stk2.pop());
		
	}

}
