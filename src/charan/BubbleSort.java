package charan;

public class BubbleSort {

	public static void main(String[] args)
	{
		int arr[]= {10,9,8,7,6};
		int size=arr.length;
		int temp=0;
		
		for(int i:arr) {
		System.out.print(i+" ");	
			}
		
		for(int i=0;i<size;i++)
		{
			for(int j=0;j<size-1;j++)
			{
				if(arr[j]>arr[j+1])
				{
		           temp=arr[j];
		           arr[j]=arr[j+1];
		           arr[j+1]=temp;
				}
			}
		}
		System.out.println();
		for(int i:arr) {
			System.out.print(i+" ");
		}
	}
}
