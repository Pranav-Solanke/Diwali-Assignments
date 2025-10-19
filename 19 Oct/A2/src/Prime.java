//Generate all prime numbers up to n 
//o Input: Integer n 
//o Output: List of primes ≤ n

import java.util.Scanner;

public class Prime {
	
	public static boolean isPrime(int n)
	{
		if(n<2)
			return false;
		for(int i=2;i<n;i++)// for (int i = 2; i * i <= n; i++) { //optimized : check till sqrt(n)
		{
			if(n%i==0)
			{
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int n = sc.nextInt();
		
		for(int i=1;i<=n;i++)
		{
			if(isPrime(i))
			System.out.println(i + " ");
		}
	}

}
