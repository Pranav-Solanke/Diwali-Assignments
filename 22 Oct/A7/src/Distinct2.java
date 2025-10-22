// You are given an array of size n that contains distinct numbers from 0 to n. Your 
//task is to find the one number that is missing from the array. 

//m2
public class Distinct2 {

	public static void main(String[] args)
	{
		int [] arr = {3,1,0,4,5};
		int n = arr.length;
		
		int expectedSum = n*(n+1)/2; //sum of number in series formula
		int actualSum = 0;
		
		for(int i=0;i<n;i++)
		{
			actualSum = actualSum + arr[i];
		}
		
		int missing = expectedSum - actualSum;
		
		System.out.println("Missing number is "+missing);
	}

}
