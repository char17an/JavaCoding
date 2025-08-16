package charan;
import java.util.Scanner;

public class ArrayProduct {

	public static  void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter length of array:");
		int len=sc.nextInt();
		
		int arr[] = new int[len];
		int arr1[]=new int[len];
		for(int i=0;i<len;i++) {
			System.out.println("enter elemnt:");
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<len;i++) {
			for(int j=0;j<len;j++) {
				if(i!=j) {
				arr1[i]*=arr[j];
			}
		}
		}
		for(int nums:arr1) {
			System.out.println(nums);
		}
	}//wrong, not working
}
