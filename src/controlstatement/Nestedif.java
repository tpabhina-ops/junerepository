package controlstatement;

public class Nestedif {
	public static void main(String[] args)
	{
		//TODO Auto-generated method stub
		// Syntax 
		int num = 10;
		if (num%2==0)
		{
			
			if(num>0)
			{
				System.out.println("The given numberb is positive and even");
			}
		}
		
		//Syntax 2
		int num1=10;
		if(num1%2==0)
		{
			if(num>20)
			{
			System.out.println("The number is even");
			}
			else
			{
		
		System.out.println("The number is even and not greater than20");
	}
	
	

	}
	// Syntax 3
	int num2=10;
	if(num2%2==0)
	{
		
		if (num2>0)
		{
			System.out.println("The number is even and not positive");
		}
	    }
	else
	{
		System.out.println("The number is even and not positive");
	}
	}
	else
	{
		System.out.println("The number is even");
	     
	}
	}
	
		}
	
	
