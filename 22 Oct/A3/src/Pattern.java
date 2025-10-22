// Print number pattern (e.g., triangle, pyramid) 
//o Input: Rows r 
//o Output: Pattern using loops

import java.util.Scanner;

public class Pattern {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a num");
		int n = sc.nextInt();
		
		for(int i=1;i<=n;i++)//triangle
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+ " ");
			}
			System.out.println();
		}
		
		for(int i=1;i<=n;i++)//pyramid
		{
			for(int k=i;k<n;k++)
			{
				System.out.print(" ");
			}
			
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+ " ");
			}
			System.out.println();
		}
	}

}
