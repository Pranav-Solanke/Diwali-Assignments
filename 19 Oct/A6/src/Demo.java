//1. You are given an array of strings. Your task is to determine the length of the 
//longest string in the array. 
public class Demo {

	public static void main(String[] args)
	{
		String [] str = {"hey","hi","hello"};
		int max = str[0].length();
		
		for(int i=0;i<str.length;i++)
		{
			if(str[i].length()>max)
			max = str[i].length();
		}
		
		System.out.println("Length of Longest string is "+max);
	}

}
