import java.util.Scanner;

public class HcfLcm {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter 2 nums");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		int HCF=1;
		int LCM=b;
		
		for(int i=1;i<a;i++)//HCF
		{
			if(a%i==0 && b%i==0)
			{
				HCF = i;
			}
		}
		
		System.out.println("HCF is "+ HCF);
		
		for(int i=b;i<a*b;i++)//LCM
		{
			if(i%a==0 && i%b==0)
			{
				LCM = i;
				break;
			}
		}
		
		System.out.println("LCM is "+LCM);
	}
	
//	// Find HCF using Euclid's algorithm
//    while (b != 0) {
//        int temp = b;
//        b = a % b;
//        a = temp;
//    }
//
//    //we can find lcm by using the formula a*b = HCF*LCM
//    int gcd = a;
//    int lcm = (num1 * num2) / gcd;
//
//    System.out.println("GCD (HCF) = " + gcd);
//    System.out.println("LCM = " + lcm);
}
