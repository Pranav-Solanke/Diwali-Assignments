// You are given an array of size n that contains distinct numbers from 0 to n. Your 
//task is to find the one number that is missing from the array. 

//m1
public class Distinct {

	public static void main(String[] args)
	{
		int [] arr = {3,1,0,4,5};
		int n = arr.length;
		
		int missing=0;
		boolean flag =false;
		
		for(int i=0;i<=n;i++)
		{
			flag =false;
			for(int j=0;j<n;j++)
			{
				if(i==arr[j])
				{
					flag=true;
					break;
				}
			}
			if(flag==false)
			{
				missing=i;
				System.out.println("the missing number is "+missing);
			}
		}
	}

}
