package charan;
import java.util.Scanner;

public class GreatestCommonDivisor {

	
	int greatestCD(int nums[]) {
		
		int gcd1=0;
		int small=nums[0];
		int large=0;
		
		for(int i=0;i<5;i++) {
			if(nums[i]<small) {
				small=nums[i];
				
			}
		}
		for(int i=0;i<5;i++) {
			if(nums[i]>large) {
				large=nums[i];
			}
		}
		for(int i=1;i<5;i++) {
		  if(small%i==0 && large%i==0) {
			  gcd1=i;
		  }
				
		}
		return gcd1;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		int nums[]= new int[10];
		
		for(int i=0;i<5;i++) {
			System.out.println("Enter element "+i);
			nums[i]=sc.nextInt();
		}
		int gcd=0;
		
		GreatestCommonDivisor  obj=new GreatestCommonDivisor();
		gcd=obj.greatestCD(nums);
		System.out.println("the gcd is:"+gcd);
		
		sc.close();
	}
}
