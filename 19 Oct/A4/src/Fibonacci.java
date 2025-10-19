//Generate Fibonacci series up to n terms 
//o Input: Integer n 
//o Output: First n Fibonacci numbers

import java.util.Scanner;

public class Fibonacci
{
	public static void fibo(int n)
	{
		int a=0,b=1,temp=a+b;
		for(int i=1;i<=n;i++)
		{
			System.out.println(a+ " ");//remember to print a
			a=b;
			b=temp;
			temp=a+b;
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int n = sc.nextInt();
		
		fibo(n);
	}

}
