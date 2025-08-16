package charan;

import java.util.Scanner;

public class linearsearch {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		//Linear Search program
		
		int arr[]=new int[10];
		
		int i;
		for(i=0;i<10;i++) {
			
		System.out.println("Enter elements["+i+"]:");
		arr[i]=sc.nextInt();
		  }
		
		System.out.println("Enter search element:");
		int key=sc.nextInt();
		
		int flag=0;
		
		for(i=0;i<10;i++) {
			if(arr[i]==key) {
				flag=1;
		}		
		          }
				
		if (flag==1)
		{
			System.out.println("Found");
		}
		else
			System.out.println("not found");

	}
}
	

