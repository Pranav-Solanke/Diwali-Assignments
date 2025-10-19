//Check if a number is prime 
//o Input: Integer n 
//o Output: True if prime, False otherwise

import java.util.Scanner;

public class Prime {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int n = sc.nextInt();
		
		boolean valid=true;
		
		if(n<2)
		valid=false;
		
		for(int i=2;i<n;i++)
		{
			if(n%i==0)
			{
				valid = false;
			}
		}
		
		if(valid)
		{
			System.out.println("Number is Prime");
		}
		else
		{
			System.out.println("Number is not prime");
		}
	}

}
