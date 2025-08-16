package charan;

import java.util.Scanner;

public class BinarySearch1 {

	public int search(int[] arr,int key) {
		 
		int start=0;
		int end=arr.length-1;
		int mid=-1;
		
		while(start<=end) {
			 mid=start+end/2;
			
			if(key<arr[mid]) {
				end=mid-1;
			}
			else if(arr[mid]<key){
				start=mid+1;
			}
			
			else
			{
				 
					return mid;
				
			}
		}
		return mid;
		
	}
		
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int arr[]=new int[5];
		
		for(int i=0;i<5;i++) {
			System.out.println("Enter element["+i+"] (in ascending order)");
			arr[i]=sc.nextInt();
			}
		System.out.println("Enter element to search");
	    int key=sc.nextInt();
	    //slightly wrong logic at the top
	    BinarySearch1 obj=new BinarySearch1();
	    int ans = obj.search(arr,key);
	 
	    if(ans==-1) {
	    	System.out.println("Not found");
	    }
	    else
	    System.out.println("Found");
	}
}
