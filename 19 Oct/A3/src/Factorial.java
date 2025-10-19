//Calculate factorial of a number 
//o Input: Integer n 
//o Output: n! (e.g., 5! = 120) 

import java.util.Scanner;

public class Factorial
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int n = sc.nextInt();
		
		int fact=1;
		
		for(int i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		
		System.out.println("factorial is "+fact);
	}

}
