package DAY1;
import java.util.Scanner;
public class simple_calculator {

	public static void main(String[] args) {
		Scanner p=new Scanner(System.in);
		System.out.println("Enter 2 numbers=");
		int a=p.nextInt();
		int b=p.nextInt();
		char c=p.next().charAt(0);
	    switch(c)
	    {
	    	case '+':
	    	{
	    		System.out.println("Addition="+(a+b));
	    		break;
	    	}
	    	case '-':
	    	{
	    		System.out.println("Subtraction="+(a-b));
	    		break;
	    	}
	    	case '*':
	    	{
	    		System.out.println("Multiplication="+(a*b));
	    		break;
	    	}
	    	case '/':
	    	{
	    		if (b!=0) 
	    		{
	    		System.out.println("Division="+(a/b));
	    		break;
	    		}
	    	
	    		else {
	    			System.out.println("Enter the b value greater than 0");
	    		}
	    	}
	    	default:
	    	{
	    		System.out.println("no case is satisfied");
	    	}
	    		
	    }
	    
	}}

