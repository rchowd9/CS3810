import java.util.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class InfixtoPrefix 
{
	
	public static String infixToPrefix(String infix) 
	{
		Stack<String> stackOperand = new Stack<>();
		Stack<Character> stackOperator = new Stack<>();
		
		for (int i = infix.length() - 1; i >= 0; i--)
		{
			char c = infix.charAt(i);
			
			if (isLetterOrNum(c))
			{
				stackOperand.push("" + c);
			}
			
			else if (c == ')')
			{
				stackOperator.push(c);
			}
			
			else if (c == '(')
			{
				while(!stackOperator.isEmpty() && stackOperator.peek() != ')')
				{
					operatorProces(stackOperand, stackOperator);
				}
				
				if (!stackOperator.isEmpty() && stackOperator.peek() == ')')
				{
					stackOperator.pop();
				}
			}
			
			else if(isAnOperator(c))
			{
				while(!stackOperator.isEmpty() && getOrder(stackOperator.peek()) > getOrder(c))
				{
					operatorProces(stackOperand, stackOperator);
				}
				stackOperator.push(c);
			}
		}
		
		while (!stackOperator.isEmpty())
		{
			operatorProces(stackOperand, stackOperator);
		}
		
		if (!stackOperand.isEmpty())
		{
			return stackOperand.pop();
		}
		return "";
	}
	
	private static void operatorProces(Stack<String> stackOperand, Stack<Character> stackOperator) 
	{
        if (stackOperator.isEmpty() || stackOperand.size() < 2) 
        {
            return;
        }
        char operator = stackOperator.pop();
        String operand1 = stackOperand.pop();
        String operand2 = stackOperand.pop();
        
        String expression = operator + operand1 + operand2;
        stackOperand.push(expression);
    }
	
	private static boolean isAnOperator(char c)
	{
		return (c == '+' || c == '-' || c == '*' || c == '/' || c == '^');
	}
	
	private static int getOrder(char oper)
	{
		if (oper == '+' || oper == '-')
		{
			return 1;
		}
		else if (oper == '*' || oper == '/')
		{
			return 2;
		}
		else if (oper == '^')
		{
			return 3;
		}
		return 0;
	}
	
	private static boolean hasGreaterOrSamePreced(char operator1, char operator2)
	{
		int preced1 = getOrder(operator1);
		int preced2 = getOrder(operator2);
		if (preced1 == preced2)
		{
			if (operator1 == '^')
			{
				return false;
			}
			else
			{
				return true;
			}
		}
		return preced1 > preced2;
	}
	
	private static boolean isLetterOrNum(char c)
	{
		return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
	}
	
	public static void main(String[] args) {
		
		try {
		    String sCurrentLine;
			// read the input file in1.txt
			BufferedReader br = new BufferedReader(new FileReader("in1.txt"));
			System.out.println("reading input file: in1.txt");
			while ((sCurrentLine = br.readLine()) != null) {
				String prefix = infixToPrefix(sCurrentLine);
				System.out.println("Infix notation " + sCurrentLine + " in Prefix notation is " + prefix);
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
