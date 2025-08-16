public class Prime {

	public static void main(String[] args) {
		
		int num=101;
		
		int flag=1;
		
		for(int i=2;i<num/2;i++){
		   if(num%i==0) {
		    flag=0;
		    break;
		   }
	}
		if(flag==1)
			System.out.println("It is a Prime");
		else
			System.out.println("It is not a Prime");
	  }
}
