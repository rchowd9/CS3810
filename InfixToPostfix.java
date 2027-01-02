import java.util.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class InfixToPostfix 
{
	
	public static String infixToPostfix(String infix) 
	{
		StringBuilder postfixRes = new StringBuilder();
		Stack<Character> stackOperator = new Stack<>();
		int index = 0;
		
		while (index < infix.length())
		{
			char c = infix.charAt(index);
			if (isLetterOrNum(c))
			{
				postfixRes.append(c);
			}
			
			else if (c == '(')
			{
				stackOperator.push(c);
			}
			
			else if (c == ')')
			{
				while (!stackOperator.isEmpty() && stackOperator.peek() != '(')
				{
					postfixRes.append(stackOperator.pop());
				}
				
				if (!stackOperator.isEmpty() && stackOperator.peek() == '(')
				{
					stackOperator.pop();
				}
			}
			
			else if (isAnOperator(c))
			{
				while (!stackOperator.isEmpty() && stackOperator.peek() != '(' && hasGreaterOrSamePreced(stackOperator.peek(), c))
				{
					postfixRes.append(stackOperator.pop());
				}
				stackOperator.push(c);
			}
			index++;
		}
		
		while (!stackOperator.isEmpty())
		{
			postfixRes.append(stackOperator.pop());
		}
		return postfixRes.toString();
		
	}
	
	private static boolean isLetterOrNum(char c)
	{
		return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
	}
	
	private static boolean isAnOperator(char c)
	{
		return (c == '+' || c == '-' || c == '*' || c == '/' || c == '^');
	}
	
	private static int getOrder(char oper)
	{
		if (oper == '+')
		{
			return 1;
		}
		else if (oper == '-')
		{
			return 1;
		}
		else if (oper == '*')
		{
			return 2;
		}
		else if (oper == '/')
		{
			return 2;
		}
		else if (oper == '^')
		{
			return 3;
		}
		else
		{
			return 0;
		}
	}
	
	private static boolean hasGreaterOrSamePreced(char operator1, char operator2)
	{
		int preced1 = getOrder(operator1);
		int preced2 = getOrder(operator2);
		return preced1 >= preced2;
	}
	
	
	public static void main(String[] args) 
	{
		
		try 
		{
		    String sCurrentLine;
			// read the input file in1.txt
			BufferedReader br = new BufferedReader(new FileReader("in1.txt"));
			System.out.println("reading input file: in1.txt");
			while ((sCurrentLine = br.readLine()) != null) 
			{
				String postfix = infixToPostfix(sCurrentLine);
				System.out.println("Infix notation " + sCurrentLine + " in Postfix notation is " + postfix);
			}
			
		} 
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}
}

