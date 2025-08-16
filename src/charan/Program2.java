package charan;

public class Program2 {

	
	    public int majorityElement(int[] nums) {
	        int n=nums.length;
	        int count=0;
	        
	        for(int i=0;i<n;i++) {
	          for(int j=i+1;j<n;j++){
	          
	            if(nums[i]==nums[j]){
	                count++;
	                
	            }
	            if(count>=(n/2)){
	               
	            	return nums[i];
	            }
	        }
	        }
	   return 0;
	   }
	    public static void main(String[] args) {
	    	int nums[]= {2,2,1,1,1,2,2};
	    	
	    	Program2 obj= new Program2();
	    int output=	obj.majorityElement(nums);
	    System.out.println(output);
	    }
	}

